package com.disney.wdpro.profile_ui.config;

import android.content.Context;
import android.graphics.Typeface;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.profile_ui.manager.OneKeyLoginManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.DensityUtils;
import com.mobile.auth.gatewayauth.PhoneNumberAuthHelper;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000fH\u0004J\b\u0010\u001a\u001a\u00020\u0018H&J\u0006\u0010\u001b\u001a\u00020\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/profile_ui/config/BaseUIConfig;", "", "mActivity", "Landroidx/fragment/app/FragmentActivity;", "mAuthHelper", "Lcom/mobile/auth/gatewayauth/PhoneNumberAuthHelper;", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/mobile/auth/gatewayauth/PhoneNumberAuthHelper;)V", "getMActivity", "()Landroidx/fragment/app/FragmentActivity;", "setMActivity", "(Landroidx/fragment/app/FragmentActivity;)V", "mContext", "Landroid/content/Context;", "mScreenWidthDp", "", "getMScreenWidthDp", "()I", "setMScreenWidthDp", "(I)V", "mScreenHeightDp", "getMScreenHeightDp", "setMScreenHeightDp", "updateScreenSize", "", "authPageScreenOrientation", "configAuthPage", "onResume", "Companion", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseUIConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentActivity mActivity;
    public PhoneNumberAuthHelper mAuthHelper;
    public Context mContext;
    private int mScreenHeightDp;
    private int mScreenWidthDp;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/config/BaseUIConfig$Companion;", "", "<init>", "()V", "init", "Lcom/disney/wdpro/profile_ui/config/BaseUIConfig;", ActionFloatingViewItem.a, "Landroidx/fragment/app/FragmentActivity;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "authHelper", "Lcom/mobile/auth/gatewayauth/PhoneNumberAuthHelper;", "listener", "Lcom/disney/wdpro/profile_ui/manager/OneKeyLoginManager$OneKeyLoginListener;", "createTypeface", "Landroid/graphics/Typeface;", "mContext", "Landroid/content/Context;", "fileName", "", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Typeface createTypeface(Context mContext, String fileName) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            return Typeface.createFromAsset(mContext.getAssets(), fileName);
        }

        public final BaseUIConfig init(FragmentActivity activity, ACPUtils acpUtils, PhoneNumberAuthHelper authHelper, OneKeyLoginManager.OneKeyLoginListener listener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Intrinsics.checkNotNullParameter(authHelper, "authHelper");
            Intrinsics.checkNotNullParameter(listener, "listener");
            return new FullPortConfig(activity, acpUtils, authHelper, listener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseUIConfig(FragmentActivity mActivity, PhoneNumberAuthHelper mAuthHelper) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mAuthHelper, "mAuthHelper");
        this.mActivity = mActivity;
        this.mAuthHelper = mAuthHelper;
        this.mContext = mActivity.getApplicationContext();
    }

    public abstract void configAuthPage();

    protected final FragmentActivity getMActivity() {
        return this.mActivity;
    }

    public final int getMScreenHeightDp() {
        return this.mScreenHeightDp;
    }

    public final int getMScreenWidthDp() {
        return this.mScreenWidthDp;
    }

    public void onResume() {
    }

    protected final void setMActivity(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
        this.mActivity = fragmentActivity;
    }

    public final void setMScreenHeightDp(int i) {
        this.mScreenHeightDp = i;
    }

    public final void setMScreenWidthDp(int i) {
        this.mScreenWidthDp = i;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    protected final void updateScreenSize(int authPageScreenOrientation) {
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context = this.mContext;
        int iPxToDip = densityUtils.pxToDip(context, densityUtils.getScreenRealHeight(context));
        Context context2 = this.mContext;
        int iPxToDip2 = densityUtils.pxToDip(context2, densityUtils.getScreenRealWidth(context2));
        int rotation = this.mActivity.getWindowManager().getDefaultDisplay().getRotation();
        if (authPageScreenOrientation == 3) {
            authPageScreenOrientation = this.mActivity.getRequestedOrientation();
        }
        if (authPageScreenOrientation == 0) {
            rotation = 1;
        } else if (authPageScreenOrientation == 1) {
            rotation = 2;
        } else if (authPageScreenOrientation == 6) {
            rotation = 1;
        } else if (authPageScreenOrientation == 7) {
            rotation = 2;
        } else if (authPageScreenOrientation == 11) {
            rotation = 1;
        } else if (authPageScreenOrientation == 12) {
            rotation = 2;
        }
        if (rotation != 0) {
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation != 3) {
                        return;
                    }
                }
            }
            this.mScreenWidthDp = iPxToDip;
            this.mScreenHeightDp = iPxToDip2;
            return;
        }
        this.mScreenWidthDp = iPxToDip2;
        this.mScreenHeightDp = iPxToDip;
    }
}
