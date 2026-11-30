package com.disney.wdpro.tangram_ui.mycenter.aboutRules;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.tangram.SettingsPageProvider;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.di.TangramUIComponentProvider;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0002H\u0002J\u0018\u0010#\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u0002H\u0002J\u0018\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006%"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/aboutRules/AboutRulesHeaderCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/mycenter/aboutRules/AboutRulesHeaderView;", "<init>", "()V", "appInfoTextView", "Landroidx/appcompat/widget/AppCompatTextView;", "appIconImageView", "Landroidx/appcompat/widget/AppCompatImageView;", "secretSettingsCount", "", "isSecretSettingsUnlocked", "", "UNLOCK_SECRET_COUNT", "", "SECRET_SETTINGS_KEY", "", "appConfig", "Lcom/disney/wdpro/support/AppConfiguration;", "getAppConfig", "()Lcom/disney/wdpro/support/AppConfiguration;", "setAppConfig", "(Lcom/disney/wdpro/support/AppConfiguration;)V", "settingsPageProvider", "Lcom/disney/wdpro/tangram/SettingsPageProvider;", "getSettingsPageProvider", "()Lcom/disney/wdpro/tangram/SettingsPageProvider;", "setSettingsPageProvider", "(Lcom/disney/wdpro/tangram/SettingsPageProvider;)V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "initListeners", "initView", "initData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AboutRulesHeaderCell extends BaseCompositeCellWrapper<AboutRulesHeaderView> {

    @Inject
    public AppConfiguration appConfig;
    private AppCompatImageView appIconImageView;
    private AppCompatTextView appInfoTextView;
    private boolean isSecretSettingsUnlocked;
    private short secretSettingsCount;

    @Inject
    public SettingsPageProvider settingsPageProvider;
    private final int UNLOCK_SECRET_COUNT = 10;
    private final String SECRET_SETTINGS_KEY = "secret_key";

    private final void initData(AboutRulesHeaderView wrapperView, SegmentBean cardData) {
        this.appInfoTextView = (AppCompatTextView) wrapperView.findViewById(R.id.app_info_textview);
        this.appIconImageView = (AppCompatImageView) wrapperView.findViewById(R.id.app_icon_imageview);
        this.isSecretSettingsUnlocked = SharedPreferenceUtility.getBoolean(wrapperView.getContext(), this.SECRET_SETTINGS_KEY, false);
    }

    private final void initListeners(final AboutRulesHeaderView wrapperView) {
        AppCompatImageView appCompatImageView = this.appIconImageView;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appIconImageView");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.mycenter.aboutRules.AboutRulesHeaderCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutRulesHeaderCell.initListeners$lambda$0(this.f$0, wrapperView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListeners$lambda$0(AboutRulesHeaderCell aboutRulesHeaderCell, AboutRulesHeaderView aboutRulesHeaderView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!aboutRulesHeaderCell.getSettingsPageProvider().isReleasePackage()) {
            short s = (short) (aboutRulesHeaderCell.secretSettingsCount + 1);
            aboutRulesHeaderCell.secretSettingsCount = s;
            if (s == aboutRulesHeaderCell.UNLOCK_SECRET_COUNT) {
                aboutRulesHeaderCell.isSecretSettingsUnlocked = true;
                SharedPreferenceUtility.putBoolean(aboutRulesHeaderView.getContext(), aboutRulesHeaderCell.SECRET_SETTINGS_KEY, true);
            }
            if (aboutRulesHeaderCell.isSecretSettingsUnlocked) {
                AppCompatImageView appCompatImageView = aboutRulesHeaderCell.appIconImageView;
                if (appCompatImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appIconImageView");
                    appCompatImageView = null;
                }
                appCompatImageView.setClickable(false);
                SettingsPageProvider settingsPageProvider = aboutRulesHeaderCell.getSettingsPageProvider();
                Context context = aboutRulesHeaderView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                settingsPageProvider.goSettingsActivity(context);
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initView(SegmentBean cardData, AboutRulesHeaderView wrapperView) {
        String appVersionName = getAppConfig().getAppVersionName();
        Intrinsics.checkNotNull(appVersionName);
        List listSplit$default = StringsKt.split$default((CharSequence) appVersionName, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 3 && Intrinsics.areEqual(CollectionsKt.last(listSplit$default), "0")) {
            appVersionName = CollectionsKt.joinToString$default(CollectionsKt.take(listSplit$default, 2), ".", null, null, 0, null, null, 62, null);
        }
        AppCompatTextView appCompatTextView = this.appInfoTextView;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appInfoTextView");
            appCompatTextView = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = wrapperView.getContext().getString(R.string.app_version_info);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{appVersionName, getAppConfig().getAppBuildNumber()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        appCompatTextView.setText(str);
    }

    public final AppConfiguration getAppConfig() {
        AppConfiguration appConfiguration = this.appConfig;
        if (appConfiguration != null) {
            return appConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appConfig");
        return null;
    }

    public final SettingsPageProvider getSettingsPageProvider() {
        SettingsPageProvider settingsPageProvider = this.settingsPageProvider;
        if (settingsPageProvider != null) {
            return settingsPageProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("settingsPageProvider");
        return null;
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(AboutRulesHeaderView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Context context = wrapperView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ComponentCallbacks2 application = ((Activity) context).getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.tangram_ui.di.TangramUIComponentProvider");
        ((TangramUIComponentProvider) application).getTangramUIComponent().inject(this);
        initData(wrapperView, cardData);
        initView(cardData, wrapperView);
        initListeners(wrapperView);
    }

    public final void setAppConfig(AppConfiguration appConfiguration) {
        Intrinsics.checkNotNullParameter(appConfiguration, "<set-?>");
        this.appConfig = appConfiguration;
    }

    public final void setSettingsPageProvider(SettingsPageProvider settingsPageProvider) {
        Intrinsics.checkNotNullParameter(settingsPageProvider, "<set-?>");
        this.settingsPageProvider = settingsPageProvider;
    }
}
