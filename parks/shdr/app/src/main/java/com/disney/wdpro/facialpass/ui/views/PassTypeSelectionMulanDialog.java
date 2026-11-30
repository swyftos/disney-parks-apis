package com.disney.wdpro.facialpass.ui.views;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import com.disney.wdpro.support.views.DebouncedOnClickListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassTypeSelectionMulanDialog extends Dialog {
    private static final double WIDTH_SCREEN_RATIO = 0.9d;
    private ACPUtils acpUtils;
    private TextView childPassDescription;
    private LinearLayout childPassLayout;
    private TextView childPassTitle;
    private Context context;
    private TextView dialogNote;
    private TextView dialogTitle;
    private TextView disabledPassDescription;
    private LinearLayout disabledPassLayout;
    private TextView disabledPassTitle;
    private TextView otherPassDescription;
    private LinearLayout otherPassLayout;
    private TextView otherPassTitle;
    private PassTypeSelectionCallBack passTypeSelectionCallBack;
    private FacialPassConstants.RedeemTarget redeemTarget;
    private String selectedPassType;
    private TextView seniorPassDescription;
    private LinearLayout seniorPassLayout;
    private TextView seniorPassTitle;

    public interface PassTypeSelectionCallBack {
        void onNoneSelected();

        void onSelectedPass(String str);
    }

    public PassTypeSelectionMulanDialog(Context context, String str, FacialPassConstants.RedeemTarget redeemTarget, ACPUtils aCPUtils) {
        super(context, R.style.mulan_dialog);
        this.context = context;
        this.selectedPassType = str;
        this.redeemTarget = redeemTarget;
        this.acpUtils = aCPUtils;
    }

    private void init() {
        setContentView(LayoutInflater.from(this.context).inflate(com.disney.wdpro.facialpass.R.layout.pass_type_selection_mulan_dialog, (ViewGroup) null));
        this.dialogTitle = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.pass_type_selection_dialog_title);
        this.dialogNote = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.pass_type_selection_dialog_note);
        this.childPassLayout = (LinearLayout) findViewById(com.disney.wdpro.facialpass.R.id.child_pass_layout);
        this.childPassTitle = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.child_pass_title);
        this.childPassDescription = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.child_pass_description);
        this.seniorPassLayout = (LinearLayout) findViewById(com.disney.wdpro.facialpass.R.id.senior_pass_layout);
        this.seniorPassTitle = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.senior_pass_title);
        this.seniorPassDescription = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.senior_pass_description);
        this.disabledPassLayout = (LinearLayout) findViewById(com.disney.wdpro.facialpass.R.id.disabled_pass_layout);
        this.disabledPassTitle = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.disabled_pass_title);
        this.disabledPassDescription = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.disabled_pass_description);
        this.otherPassLayout = (LinearLayout) findViewById(com.disney.wdpro.facialpass.R.id.other_pass_layout);
        this.otherPassTitle = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.other_pass_title);
        this.otherPassDescription = (TextView) findViewById(com.disney.wdpro.facialpass.R.id.other_pass_description);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setLayoutContent();
        setLayoutVisibility();
        setCancelable(false);
        setCustumWidth();
        setClickLisnters();
    }

    private void setClickLisnters() {
        long j = 1000;
        this.childPassLayout.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.views.PassTypeSelectionMulanDialog.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                if (PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack != null) {
                    PassTypeSelectionMulanDialog.this.selectedPassType = "child";
                    PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack.onSelectedPass(PassTypeSelectionMulanDialog.this.selectedPassType);
                    PassTypeSelectionMulanDialog.this.dismiss();
                }
            }
        });
        this.seniorPassLayout.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.views.PassTypeSelectionMulanDialog.2
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                if (PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack != null) {
                    PassTypeSelectionMulanDialog.this.selectedPassType = FacialPassConstants.AgeGroup.SENIOR;
                    PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack.onSelectedPass(PassTypeSelectionMulanDialog.this.selectedPassType);
                    PassTypeSelectionMulanDialog.this.dismiss();
                }
            }
        });
        this.disabledPassLayout.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.views.PassTypeSelectionMulanDialog.3
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                if (PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack != null) {
                    PassTypeSelectionMulanDialog.this.selectedPassType = FacialPassConstants.AgeGroup.DISABLED;
                    PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack.onSelectedPass(PassTypeSelectionMulanDialog.this.selectedPassType);
                    PassTypeSelectionMulanDialog.this.dismiss();
                }
            }
        });
        this.otherPassLayout.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facialpass.ui.views.PassTypeSelectionMulanDialog.4
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                if (PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack != null) {
                    PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack.onNoneSelected();
                    PassTypeSelectionMulanDialog.this.dismiss();
                }
            }
        });
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.disney.wdpro.facialpass.ui.views.PassTypeSelectionMulanDialog.5
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4 || keyEvent.getRepeatCount() != 0) {
                    return false;
                }
                if (TextUtils.isEmpty(PassTypeSelectionMulanDialog.this.selectedPassType) && PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack != null) {
                    PassTypeSelectionMulanDialog.this.passTypeSelectionCallBack.onNoneSelected();
                }
                PassTypeSelectionMulanDialog.this.dismiss();
                return false;
            }
        });
    }

    private void setCustumWidth() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (((double) this.context.getResources().getDisplayMetrics().widthPixels) * WIDTH_SCREEN_RATIO);
        window.setAttributes(attributes);
    }

    private void setLayoutContent() {
        FacialPassSetting facialPassSetting;
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils == null || (facialPassSetting = aCPUtils.getFacialPassSetting()) == null) {
            return;
        }
        showTextViewContent(this.dialogTitle, facialPassSetting.getSelectPassAlertTitle());
        showTextViewContent(this.dialogNote, facialPassSetting.getSelectPassAlertNote());
        this.childPassTitle.setText(facialPassSetting.getChildPassButton());
        showTextViewContent(this.childPassDescription, facialPassSetting.getChildPassButtonDescription());
        this.seniorPassTitle.setText(facialPassSetting.getSeniorPassButton());
        showTextViewContent(this.seniorPassDescription, facialPassSetting.getSeniorPassButtonDescription());
        this.disabledPassTitle.setText(facialPassSetting.getDisabledPassButton());
        showTextViewContent(this.disabledPassDescription, facialPassSetting.getDisabledPassButtonDescription());
        this.otherPassTitle.setText(facialPassSetting.getOtherPassButton());
        showTextViewContent(this.otherPassDescription, facialPassSetting.getOtherPassButtonDescription());
    }

    private void setLayoutVisibility() {
        FacialPassConstants.RedeemTarget redeemTarget = FacialPassConstants.RedeemTarget.CHILDREN;
        FacialPassConstants.RedeemTarget redeemTarget2 = this.redeemTarget;
        if (redeemTarget == redeemTarget2) {
            this.childPassLayout.setVisibility(0);
            this.seniorPassLayout.setVisibility(8);
        } else if (FacialPassConstants.RedeemTarget.MYSELF == redeemTarget2) {
            this.childPassLayout.setVisibility(8);
            this.seniorPassLayout.setVisibility(0);
        } else {
            this.childPassLayout.setVisibility(0);
            this.seniorPassLayout.setVisibility(0);
        }
    }

    private void showTextViewContent(TextView textView, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        init();
    }

    public void setPassTypeSelectionCallBack(PassTypeSelectionCallBack passTypeSelectionCallBack) {
        this.passTypeSelectionCallBack = passTypeSelectionCallBack;
    }
}
