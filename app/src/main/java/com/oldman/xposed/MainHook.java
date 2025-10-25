package com.oldman.xposed;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XposedHelpers;
import android.util.Log;

public class MainHook implements IXposedHookLoadPackage {
    private static final String TAG = "OldManXposed";
    
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        // 目标包名，根据实际情况修改
        String targetPackage = "com.ant.helper";
        
        if (lpparam.packageName.equals(targetPackage)) {
            Log.d(TAG, "目标应用已加载: " + lpparam.packageName);
            
            try {
                // Hook VipState类
                final Class<?> vipStateClass = XposedHelpers.findClass(
                    "com.ant.helper.launcher.module.vip.model.VipState", 
                    lpparam.classLoader);
                
                // Hook getVipType方法，返回值为5
                XposedHelpers.findAndHookMethod(vipStateClass, "getVipType", new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        param.setResult(5);
                        Log.d(TAG, "getVipType方法已被Hook，返回值设置为5");
                    }
                });
                
                // Hook isVip方法，返回值为true
                XposedHelpers.findAndHookMethod(vipStateClass, "isVip", new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        param.setResult(true);
                        Log.d(TAG, "isVip方法已被Hook，返回值设置为true");
                    }
                });
                
                // Hook getName方法，返回值为'永久会员'
                XposedHelpers.findAndHookMethod(vipStateClass, "getName", new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        param.setResult("永久会员");
                        Log.d(TAG, "getName方法已被Hook，返回值设置为'永久会员'");
                    }
                });
                
                Log.d(TAG, "VipState类的所有方法Hook完成");
                
            } catch (Exception e) {
                Log.e(TAG, "Hook过程中发生错误: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}