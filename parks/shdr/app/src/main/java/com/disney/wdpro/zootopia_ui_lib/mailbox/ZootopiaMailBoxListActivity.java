package com.disney.wdpro.zootopia_ui_lib.mailbox;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaNavigationEntriesProvider;
import com.disney.wdpro.zootopia_ui_lib.acp.ZootopiaExpansionAcpUtils;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseActivity;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaActivityMailboxListBinding;
import com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.ZootopiaMailBoxCategoryAdapter;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020$H\u0014J\b\u0010+\u001a\u00020$H\u0002J\b\u0010,\u001a\u00020$H\u0002J\b\u0010-\u001a\u00020$H\u0002J\u0010\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020\"H\u0002J\b\u00100\u001a\u00020$H\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/ZootopiaMailBoxListActivity;", "Lcom/disney/wdpro/zootopia_ui_lib/base/ZootopiaBaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "zidInfoManager", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "getZidInfoManager", "()Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "setZidInfoManager", "(Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;)V", "mBindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaActivityMailboxListBinding;", "mCategoryVPAdapter", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/ZootopiaMailBoxCategoryAdapter;", "mMailBoxAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$MailBoxAcp;", "getMMailBoxAcp", "()Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$MailBoxAcp;", "mMailBoxAcp$delegate", "Lkotlin/Lazy;", "mCurrentTabIndex", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onClick", "v", "Landroid/view/View;", "onPause", "initViews", "initNavigationTab", "initCategoryViewPager", "onTabSwitch", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "loadMailBoxBackground", "Companion", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaMailBoxListActivity extends ZootopiaBaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private ZootopiaActivityMailboxListBinding mBindingView;
    private ZootopiaMailBoxCategoryAdapter mCategoryVPAdapter;
    private int mCurrentTabIndex;

    /* JADX INFO: renamed from: mMailBoxAcp$delegate, reason: from kotlin metadata */
    private final Lazy mMailBoxAcp = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListActivity$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaMailBoxListActivity.mMailBoxAcp_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public ZootopiaNavigationEntriesProvider navigationEntriesProvider;

    @Inject
    public ZootopiaZidInfoManager zidInfoManager;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/ZootopiaMailBoxListActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) ZootopiaMailBoxListActivity.class);
        }
    }

    public static final Intent createIntent(Context context) {
        return INSTANCE.createIntent(context);
    }

    private final ZootopiaExpansionAcpUtils.MailBoxAcp getMMailBoxAcp() {
        return (ZootopiaExpansionAcpUtils.MailBoxAcp) this.mMailBoxAcp.getValue();
    }

    private final void initCategoryViewPager() {
        if (this.mCategoryVPAdapter == null) {
            this.mCategoryVPAdapter = new ZootopiaMailBoxCategoryAdapter(this);
            ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding = this.mBindingView;
            ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding2 = null;
            if (zootopiaActivityMailboxListBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
                zootopiaActivityMailboxListBinding = null;
            }
            zootopiaActivityMailboxListBinding.vpCategoryContainer.setUserInputEnabled(false);
            ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding3 = this.mBindingView;
            if (zootopiaActivityMailboxListBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            } else {
                zootopiaActivityMailboxListBinding2 = zootopiaActivityMailboxListBinding3;
            }
            zootopiaActivityMailboxListBinding2.vpCategoryContainer.setAdapter(this.mCategoryVPAdapter);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initNavigationTab() {
        initCategoryViewPager();
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding = this.mBindingView;
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding2 = null;
        if (zootopiaActivityMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding = null;
        }
        zootopiaActivityMailboxListBinding.cpMailTab.setTabBackground(R.mipmap.zootopia_background_mailbox_tab_normal, R.mipmap.zootopia_background_mailbox_tab_selected);
        boolean zIsSimpleChinese = LanguageChangeManager.INSTANCE.isSimpleChinese(this);
        int i = zIsSimpleChinese ? R.mipmap.zootopia_icon_mailbox_tab_mail_cn : R.mipmap.zootopia_icon_mailbox_tab_mail_en;
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding3 = this.mBindingView;
        if (zootopiaActivityMailboxListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding3 = null;
        }
        zootopiaActivityMailboxListBinding3.cpMailTab.setTabIcon(i, i);
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding4 = this.mBindingView;
        if (zootopiaActivityMailboxListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding4 = null;
        }
        zootopiaActivityMailboxListBinding4.cpMailTab.setSelectedStatus(false);
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding5 = this.mBindingView;
        if (zootopiaActivityMailboxListBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding5 = null;
        }
        zootopiaActivityMailboxListBinding5.cpMailTab.setOnSelectedCallBack(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaMailBoxListActivity.initNavigationTab$lambda$1(this.f$0);
            }
        });
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding6 = this.mBindingView;
        if (zootopiaActivityMailboxListBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding6 = null;
        }
        zootopiaActivityMailboxListBinding6.cpCouponTab.setTabBackground(R.mipmap.zootopia_background_mailbox_tab_normal, R.mipmap.zootopia_background_mailbox_tab_selected);
        int i2 = zIsSimpleChinese ? R.mipmap.zootopia_icon_mailbox_tab_coupon_cn : R.mipmap.zootopia_icon_mailbox_tab_coupon_en;
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding7 = this.mBindingView;
        if (zootopiaActivityMailboxListBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding7 = null;
        }
        zootopiaActivityMailboxListBinding7.cpCouponTab.setTabIcon(i2, i2);
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding8 = this.mBindingView;
        if (zootopiaActivityMailboxListBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding8 = null;
        }
        zootopiaActivityMailboxListBinding8.cpCouponTab.setSelectedStatus(false);
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding9 = this.mBindingView;
        if (zootopiaActivityMailboxListBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding9 = null;
        }
        zootopiaActivityMailboxListBinding9.cpCouponTab.setOnSelectedCallBack(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaMailBoxListActivity.initNavigationTab$lambda$2(this.f$0);
            }
        });
        if (this.mCurrentTabIndex == 0) {
            ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding10 = this.mBindingView;
            if (zootopiaActivityMailboxListBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            } else {
                zootopiaActivityMailboxListBinding2 = zootopiaActivityMailboxListBinding10;
            }
            zootopiaActivityMailboxListBinding2.cpMailTab.setSelectedStatus(true);
            onTabSwitch(0);
            return;
        }
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding11 = this.mBindingView;
        if (zootopiaActivityMailboxListBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
        } else {
            zootopiaActivityMailboxListBinding2 = zootopiaActivityMailboxListBinding11;
        }
        zootopiaActivityMailboxListBinding2.cpCouponTab.setSelectedStatus(true);
        onTabSwitch(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initNavigationTab$lambda$1(ZootopiaMailBoxListActivity zootopiaMailBoxListActivity) {
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding = zootopiaMailBoxListActivity.mBindingView;
        if (zootopiaActivityMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding = null;
        }
        zootopiaActivityMailboxListBinding.cpCouponTab.setSelectedStatus(false);
        zootopiaMailBoxListActivity.onTabSwitch(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initNavigationTab$lambda$2(ZootopiaMailBoxListActivity zootopiaMailBoxListActivity) {
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding = zootopiaMailBoxListActivity.mBindingView;
        if (zootopiaActivityMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding = null;
        }
        zootopiaActivityMailboxListBinding.cpMailTab.setSelectedStatus(false);
        zootopiaMailBoxListActivity.onTabSwitch(1);
        return Unit.INSTANCE;
    }

    private final void initViews() {
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding = this.mBindingView;
        if (zootopiaActivityMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding = null;
        }
        zootopiaActivityMailboxListBinding.ivBack.setOnClickListener(this);
        initNavigationTab();
        loadMailBoxBackground();
    }

    private final void loadMailBoxBackground() {
        String mailBoxBackground = getMMailBoxAcp().getMailBoxBackground(getZidInfoManager().getSpeciesShortName());
        if (mailBoxBackground != null) {
            RequestBuilder<Drawable> requestBuilderLoad = Glide.with(this).load(mailBoxBackground);
            ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding = this.mBindingView;
            if (zootopiaActivityMailboxListBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
                zootopiaActivityMailboxListBinding = null;
            }
            requestBuilderLoad.into(zootopiaActivityMailboxListBinding.ivBackground);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaExpansionAcpUtils.MailBoxAcp mMailBoxAcp_delegate$lambda$0(ZootopiaMailBoxListActivity zootopiaMailBoxListActivity) {
        return new ZootopiaExpansionAcpUtils.MailBoxAcp(zootopiaMailBoxListActivity.getAcpUtils());
    }

    private final void onTabSwitch(int position) {
        this.mCurrentTabIndex = position;
        ZootopiaActivityMailboxListBinding zootopiaActivityMailboxListBinding = this.mBindingView;
        if (zootopiaActivityMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityMailboxListBinding = null;
        }
        zootopiaActivityMailboxListBinding.vpCategoryContainer.setCurrentItem(position, false);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final ZootopiaNavigationEntriesProvider getNavigationEntriesProvider() {
        ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider = this.navigationEntriesProvider;
        if (zootopiaNavigationEntriesProvider != null) {
            return zootopiaNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    public final ZootopiaZidInfoManager getZidInfoManager() {
        ZootopiaZidInfoManager zootopiaZidInfoManager = this.zidInfoManager;
        if (zootopiaZidInfoManager != null) {
            return zootopiaZidInfoManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("zidInfoManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    @SensorsDataInstrumented
    public void onClick(View v) {
        NBSActionInstrumentation.onClickEventEnter(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R.id.ivBack) {
            finish();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(v);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(ZootopiaMailBoxListActivity.class, this, savedInstanceState, 54);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setNavigationEntriesProvider(ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(zootopiaNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = zootopiaNavigationEntriesProvider;
    }

    public final void setZidInfoManager(ZootopiaZidInfoManager zootopiaZidInfoManager) {
        Intrinsics.checkNotNullParameter(zootopiaZidInfoManager, "<set-?>");
        this.zidInfoManager = zootopiaZidInfoManager;
    }
}
