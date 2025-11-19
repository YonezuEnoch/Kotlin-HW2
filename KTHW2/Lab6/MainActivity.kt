package com.example.lab6

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    // 1. 使用 by lazy 延遲初始化 UI 元件，提升 onCreate 的簡潔性
    private val btnToast: Button by lazy { findViewById(R.id.btnToast) }
    private val btnSnackBar: Button by lazy { findViewById(R.id.btnSnackBar) }
    private val btnDialog1: Button by lazy { findViewById(R.id.btnDialog1) }
    private val btnDialog2: Button by lazy { findViewById(R.id.btnDialog2) }
    private val btnDialog3: Button by lazy { findViewById(R.id.btnDialog3) }

    // 2. 提取常數，用於對話框列表
    private val DIALOG_ITEMS = arrayOf("選項 1", "選項 2", "選項 3", "選項 4", "選項 5")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        setupEdgeToEdge() // 提取 EdgeToEdge 設置到獨立函式
        setupListeners() // 提取所有按鈕的事件監聽
    }

    /**
     * 設定 EdgeToEdge 顯示
     */
    private fun setupEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * 設定所有按鈕的點擊監聽器
     */
    private fun setupListeners() {
        btnToast.setOnClickListener {
            showToast("預設 Toast")
        }

        btnSnackBar.setOnClickListener {
            showSnackbarWithAction(it, "按鈕式 Snackbar")
        }

        btnDialog1.setOnClickListener {
            showButtonAlertDialog()
        }

        btnDialog2.setOnClickListener {
            showListAlertDialog()
        }

        btnDialog3.setOnClickListener {
            showSingleChoiceAlertDialog()
        }
    }

    /**
     * 顯示帶有動作按鈕的 Snackbar
     */
    private fun showSnackbarWithAction(view: View, message: String) {
        Snackbar.make(view, message, Snackbar.LENGTH_SHORT)
            // 3. 使用 apply 簡化設定和顯示
            .apply {
                setAction("按鈕") {
                    showToast("已回應")
                }
                show()
            }
    }

    /**
     * 顯示按鈕式 AlertDialog
     */
    private fun showButtonAlertDialog() {
        AlertDialog.Builder(this)
            .setTitle("按鈕式 AlertDialog")
            .setMessage("AlertDialog 內容")
            // 4. 簡化 Lambda 參數，使用 _ 忽略未使用的參數
            .setNeutralButton("左按鈕") { _, _ -> showToast("左按鈕") }
            .setNegativeButton("中按鈕") { _, _ -> showToast("中按鈕") }
            .setPositiveButton("右按鈕") { _, _ -> showToast("右按鈕") }
            .show()
    }

    /**
     * 顯示列表式 AlertDialog
     */
    private fun showListAlertDialog() {
        AlertDialog.Builder(this)
            .setTitle("列表式 AlertDialog")
            // 4. 簡化 Lambda 參數，並使用 i 取代陣列索引
            .setItems(DIALOG_ITEMS) { _, i ->
                showToast("你選的是${DIALOG_ITEMS[i]}")
            }
            .show()
    }

    /**
     * 顯示單選式 AlertDialog
     */
    private fun showSingleChoiceAlertDialog() {
        var position = 0 // 5. 將變數宣告移至函式內部，使其作用域更集中
        AlertDialog.Builder(this)
            .setTitle("單選式 AlertDialog")
            // 4. 簡化 Lambda 參數
            .setSingleChoiceItems(DIALOG_ITEMS, 0) { _, i ->
                position = i
            }
            .setPositiveButton("確定") { _, _ ->
                showToast("你選的是${DIALOG_ITEMS[position]}")
            }
            .show()
    }

    /**
     * 建立 showToast 方法，顯示 Toast 訊息
     */
    private fun showToast(msg: String) {
        // 6. 使用 Toast.makeText(context, message, duration).show() 即可，不需再封裝
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}