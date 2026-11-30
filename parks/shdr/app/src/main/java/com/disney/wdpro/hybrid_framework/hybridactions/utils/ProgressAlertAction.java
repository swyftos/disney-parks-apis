package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import android.app.Dialog;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.response.HybridDialogResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.util.AdjustHeightWebView;
import com.disney.wdpro.support.util.ListTagHandler;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class ProgressAlertAction implements HybridAction {
    public static final String ENCODING = "utf-8";
    public static final String MINI_TYPE = "text/html";
    public static final String TABLE_TAG = "<table";
    private long lastShowDialogTime = 0;

    class ProgressDialogMessage {
        String confirmButton;
        String hybridParameter;
        String message;
        String otherButton;
        String title;

        ProgressDialogMessage() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HybridDialogResponse getResponseData(int i, String str, String str2) {
        HybridDialogResponse hybridDialogResponse = new HybridDialogResponse();
        HashMap<Integer, String> map = new HashMap<>();
        map.put(MapBundleKey.MapObjKey.OBJ_SL_INDEX, Integer.valueOf(i));
        map.put(UIProperty.action_value, str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("hybridParameter", str2);
        }
        hybridDialogResponse.setSelectedButton(map);
        return hybridDialogResponse;
    }

    private void setDialogContentView(Context context, String str, TextView textView, AdjustHeightWebView adjustHeightWebView) {
        if (!str.contains(TABLE_TAG)) {
            adjustHeightWebView.setVisibility(8);
            textView.setVisibility(0);
            textView.setText(Html.fromHtml(str, null, new ListTagHandler()));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        adjustHeightWebView.setMaxHeight((int) context.getResources().getDimension(R.dimen.hybrid_dialog_conent_max_height));
        adjustHeightWebView.setVisibility(0);
        textView.setVisibility(8);
        JSHookAop.loadDataWithBaseURL(adjustHeightWebView, null, str, MINI_TYPE, ENCODING, null);
        NBSWebLoadInstrument.loadDataWithBaseURL((View) adjustHeightWebView, (String) null, str, MINI_TYPE, ENCODING, (String) null);
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        ProgressDialogMessage progressDialogMessage = (ProgressDialogMessage) new Gson().fromJson(str, ProgressDialogMessage.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastShowDialogTime > 1500) {
            this.lastShowDialogTime = jCurrentTimeMillis;
            showHybridDialog(ActivityManager.getInstance().currentActivity(), callBackFunction, progressDialogMessage.title, progressDialogMessage.message, progressDialogMessage.confirmButton, progressDialogMessage.otherButton, progressDialogMessage.hybridParameter);
        }
    }

    public void showHybridDialog(Context context, final CallBackFunction callBackFunction, String str, String str2, final String str3, String str4, final String str5) {
        final String str6;
        final Dialog dialog = new Dialog(context, R.style.HybridDialogStyle);
        View viewInflate = View.inflate(context, R.layout.dialog_hybrid, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.left_button);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.right_button);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.hybrid_dialog_title);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.hybrid_dialog_content);
        AdjustHeightWebView adjustHeightWebView = (AdjustHeightWebView) viewInflate.findViewById(R.id.hybrid_webview_dialog_content);
        if (TextUtils.isEmpty(str)) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            textView3.setText(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            setDialogContentView(context, str2, textView4, adjustHeightWebView);
        }
        if (TextUtils.isEmpty(str4)) {
            textView.setVisibility(8);
            str6 = str4;
        } else {
            textView.setVisibility(0);
            str6 = str4;
            textView.setText(str6);
        }
        textView2.setText(str3);
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (context.getResources().getDisplayMetrics().widthPixels * 0.9f);
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.hybridactions.utils.ProgressAlertAction.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                dialog.dismiss();
                callBackFunction.onCallBack(new Gson().toJson(ProgressAlertAction.this.getResponseData(1, str6, str5)));
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.hybridactions.utils.ProgressAlertAction.2
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                dialog.dismiss();
                callBackFunction.onCallBack(new Gson().toJson(ProgressAlertAction.this.getResponseData(0, str3, str5)));
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        dialog.show();
    }
}
