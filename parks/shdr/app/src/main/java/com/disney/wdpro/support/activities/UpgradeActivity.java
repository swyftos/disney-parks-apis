package com.disney.wdpro.support.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.View;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.databinding.UpgradeLayoutBinding;
import com.disney.wdpro.support.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010\u001a\u001a\u00020\"H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/activities/UpgradeActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "imageRes", "", "getImageRes", "()I", "setImageRes", "(I)V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "topButtonText", "getTopButtonText", "setTopButtonText", "bottomButtonText", "getBottomButtonText", "setBottomButtonText", "buttonClickListener", "Lcom/disney/wdpro/support/activities/UpgradeActivity$ClickButtonListener;", "getButtonClickListener", "()Lcom/disney/wdpro/support/activities/UpgradeActivity$ClickButtonListener;", "setButtonClickListener", "(Lcom/disney/wdpro/support/activities/UpgradeActivity$ClickButtonListener;)V", "forceUpgradeUrl", "getForceUpgradeUrl", "setForceUpgradeUrl", "mViewBinding", "Lcom/disney/wdpro/support/databinding/UpgradeLayoutBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "ClickButtonListener", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpgradeActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FORCE_UPGRADE_CONTENT = "FORCE_UPGRADE_CONTENT";
    public static final String FORCE_UPGRADE_IMAGE_SRC = "FORCE_UPGRADE_IMAGE_SRC";
    public static final String FORCE_UPGRADE_URL = "FORCE_UPGRADE_URL";
    private String bottomButtonText;
    private ClickButtonListener buttonClickListener;
    private String content;
    private String forceUpgradeUrl;
    private int imageRes = R.drawable.upgrade_bg;
    private UpgradeLayoutBinding mViewBinding;
    private String topButtonText;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/activities/UpgradeActivity$ClickButtonListener;", "", "onTopButtonClick", "", "onBottomButtonClick", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ClickButtonListener {
        void onBottomButtonClick();

        void onTopButtonClick();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/activities/UpgradeActivity$Companion;", "", "<init>", "()V", UpgradeActivity.FORCE_UPGRADE_CONTENT, "", UpgradeActivity.FORCE_UPGRADE_URL, UpgradeActivity.FORCE_UPGRADE_IMAGE_SRC, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "upgradeContent", "upgradeUrl", "upgradeImageSrc", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String upgradeContent, String upgradeUrl, int upgradeImageSrc) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(upgradeContent, "upgradeContent");
            Intrinsics.checkNotNullParameter(upgradeUrl, "upgradeUrl");
            Intent intent = new Intent(context, (Class<?>) UpgradeActivity.class);
            intent.setFlags(268435456);
            intent.putExtra(UpgradeActivity.FORCE_UPGRADE_CONTENT, upgradeContent);
            intent.putExtra(UpgradeActivity.FORCE_UPGRADE_URL, upgradeUrl);
            intent.putExtra(UpgradeActivity.FORCE_UPGRADE_IMAGE_SRC, upgradeImageSrc);
            return intent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void onCreate$lambda$4(UpgradeActivity upgradeActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        upgradeActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setButtonClickListener() {
        UpgradeLayoutBinding upgradeLayoutBinding = this.mViewBinding;
        UpgradeLayoutBinding upgradeLayoutBinding2 = null;
        if (upgradeLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            upgradeLayoutBinding = null;
        }
        upgradeLayoutBinding.upgradeDialogContainer.topButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.UpgradeActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpgradeActivity.setButtonClickListener$lambda$6(this.f$0, view);
            }
        });
        UpgradeLayoutBinding upgradeLayoutBinding3 = this.mViewBinding;
        if (upgradeLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
        } else {
            upgradeLayoutBinding2 = upgradeLayoutBinding3;
        }
        upgradeLayoutBinding2.upgradeDialogContainer.bottomButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.UpgradeActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpgradeActivity.setButtonClickListener$lambda$8(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void setButtonClickListener$lambda$6(UpgradeActivity upgradeActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Utils.forwardToAppUpgrade(upgradeActivity, upgradeActivity.forceUpgradeUrl);
        ClickButtonListener clickButtonListener = upgradeActivity.buttonClickListener;
        if (clickButtonListener != null) {
            clickButtonListener.onTopButtonClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void setButtonClickListener$lambda$8(UpgradeActivity upgradeActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ClickButtonListener clickButtonListener = upgradeActivity.buttonClickListener;
        if (clickButtonListener != null) {
            clickButtonListener.onBottomButtonClick();
        }
        upgradeActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final String getBottomButtonText() {
        return this.bottomButtonText;
    }

    public final ClickButtonListener getButtonClickListener() {
        return this.buttonClickListener;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getForceUpgradeUrl() {
        return this.forceUpgradeUrl;
    }

    public final int getImageRes() {
        return this.imageRes;
    }

    public final String getTopButtonText() {
        return this.topButtonText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle savedInstanceState) {
        Intent intent;
        super.onCreate(savedInstanceState);
        UpgradeLayoutBinding upgradeLayoutBindingInflate = UpgradeLayoutBinding.inflate(getLayoutInflater());
        this.mViewBinding = upgradeLayoutBindingInflate;
        UpgradeLayoutBinding upgradeLayoutBinding = null;
        if (upgradeLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            upgradeLayoutBindingInflate = null;
        }
        setContentView(upgradeLayoutBindingInflate.getRoot());
        getWindow().setLayout(-1, -2);
        if (savedInstanceState == null && (intent = getIntent()) != null) {
            if (intent.hasExtra(FORCE_UPGRADE_CONTENT)) {
                this.content = getIntent().getStringExtra(FORCE_UPGRADE_CONTENT);
            }
            if (intent.hasExtra(FORCE_UPGRADE_URL)) {
                this.forceUpgradeUrl = getIntent().getStringExtra(FORCE_UPGRADE_URL);
            }
            if (intent.hasExtra(FORCE_UPGRADE_IMAGE_SRC)) {
                this.imageRes = getIntent().getIntExtra(FORCE_UPGRADE_IMAGE_SRC, R.drawable.upgrade_bg);
            }
        }
        UpgradeLayoutBinding upgradeLayoutBinding2 = this.mViewBinding;
        if (upgradeLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            upgradeLayoutBinding2 = null;
        }
        upgradeLayoutBinding2.upgradeDialogContainer.dialogImage.setImageResource(this.imageRes);
        String str = this.content;
        if (str != null) {
            UpgradeLayoutBinding upgradeLayoutBinding3 = this.mViewBinding;
            if (upgradeLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
                upgradeLayoutBinding3 = null;
            }
            upgradeLayoutBinding3.upgradeDialogContainer.dialogContent.setText(Html.fromHtml(str));
            UpgradeLayoutBinding upgradeLayoutBinding4 = this.mViewBinding;
            if (upgradeLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
                upgradeLayoutBinding4 = null;
            }
            upgradeLayoutBinding4.upgradeDialogContainer.dialogContent.setMovementMethod(LinkMovementMethod.getInstance());
        }
        String str2 = this.topButtonText;
        if (str2 != null) {
            UpgradeLayoutBinding upgradeLayoutBinding5 = this.mViewBinding;
            if (upgradeLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
                upgradeLayoutBinding5 = null;
            }
            upgradeLayoutBinding5.upgradeDialogContainer.topButton.setText(str2);
        }
        String str3 = this.bottomButtonText;
        if (str3 != null) {
            UpgradeLayoutBinding upgradeLayoutBinding6 = this.mViewBinding;
            if (upgradeLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
                upgradeLayoutBinding6 = null;
            }
            upgradeLayoutBinding6.upgradeDialogContainer.bottomButton.setText(str3);
        }
        setButtonClickListener();
        UpgradeLayoutBinding upgradeLayoutBinding7 = this.mViewBinding;
        if (upgradeLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
        } else {
            upgradeLayoutBinding = upgradeLayoutBinding7;
        }
        upgradeLayoutBinding.grayAreaLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.UpgradeActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpgradeActivity.onCreate$lambda$4(this.f$0, view);
            }
        });
    }

    public final void setBottomButtonText(String str) {
        this.bottomButtonText = str;
    }

    public final void setButtonClickListener(ClickButtonListener clickButtonListener) {
        this.buttonClickListener = clickButtonListener;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setForceUpgradeUrl(String str) {
        this.forceUpgradeUrl = str;
    }

    public final void setImageRes(int i) {
        this.imageRes = i;
    }

    public final void setTopButtonText(String str) {
        this.topButtonText = str;
    }
}
