package com.disney.wdpro.tangram_ui.mycenter;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.baidu.location.LocationConst;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyCenterSetting;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.CustomLocalDataKt;
import com.disney.wdpro.tangram.config.model.CustomLocalDataSource;
import com.disney.wdpro.tangram.config.model.CustomLocalDataSourceModel;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.di.TangramUIComponentProvider;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-./B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\u0018\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\u0018\u0010$\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u001bH\u0002J\u0018\u0010&\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010'\u001a\u00020(H\u0016J\"\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010+\u001a\u00020,H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterBottomViewCellWrapper;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterBottomView;", "<init>", "()V", "dividerLine", "Landroid/view/View;", "bottomItemRootView", "Landroidx/appcompat/widget/LinearLayoutCompat;", "image", "Landroid/widget/ImageView;", "title", "Landroid/widget/TextView;", "subTitle", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "appConfig", "Lcom/disney/wdpro/support/AppConfiguration;", "getAppConfig", "()Lcom/disney/wdpro/support/AppConfiguration;", "setAppConfig", "(Lcom/disney/wdpro/support/AppConfiguration;)V", "haveHeader", "", "initView", "", "view", "init", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "dynamicBackgroundConfiguration", "configureVersionStatus", "mePage", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "onClickHandle", "targetView", "eventType", "", "Companion", "CustomSwitchData", "CustomNewVersionData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterBottomViewCellWrapper extends StructuralCell<MyCenterBottomView> {
    public static final String APP_HAS_NEW_VERSION = "APP_HAS_NEW_VERSION";

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AppConfiguration appConfig;
    private LinearLayoutCompat bottomItemRootView;
    private View dividerLine;
    private boolean haveHeader;
    private ImageView image;
    private TextView subTitle;
    private TextView title;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterBottomViewCellWrapper$CustomNewVersionData;", "", "_newVersion", "", "<init>", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getNewVersion", "getGetNewVersion", "()Ljava/lang/Boolean;", "component1", UIProperty.action_type_copy, "(Ljava/lang/Boolean;)Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterBottomViewCellWrapper$CustomNewVersionData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class CustomNewVersionData {

        @SerializedName("newestVersion")
        private final Boolean _newVersion;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomNewVersionData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public CustomNewVersionData(Boolean bool) {
            this._newVersion = bool;
        }

        public /* synthetic */ CustomNewVersionData(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Boolean get_newVersion() {
            return this._newVersion;
        }

        public static /* synthetic */ CustomNewVersionData copy$default(CustomNewVersionData customNewVersionData, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = customNewVersionData._newVersion;
            }
            return customNewVersionData.copy(bool);
        }

        public final CustomNewVersionData copy(Boolean _newVersion) {
            return new CustomNewVersionData(_newVersion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomNewVersionData) && Intrinsics.areEqual(this._newVersion, ((CustomNewVersionData) other)._newVersion);
        }

        public final Boolean getGetNewVersion() {
            return this._newVersion;
        }

        public int hashCode() {
            Boolean bool = this._newVersion;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        public String toString() {
            return "CustomNewVersionData(_newVersion=" + this._newVersion + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterBottomViewCellWrapper$CustomSwitchData;", "", "_switch", "", "<init>", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSwitch", "getGetSwitch", "()Ljava/lang/Boolean;", "component1", UIProperty.action_type_copy, "(Ljava/lang/Boolean;)Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterBottomViewCellWrapper$CustomSwitchData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class CustomSwitchData {

        @SerializedName("switch")
        private final Boolean _switch;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomSwitchData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public CustomSwitchData(Boolean bool) {
            this._switch = bool;
        }

        public /* synthetic */ CustomSwitchData(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Boolean get_switch() {
            return this._switch;
        }

        public static /* synthetic */ CustomSwitchData copy$default(CustomSwitchData customSwitchData, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = customSwitchData._switch;
            }
            return customSwitchData.copy(bool);
        }

        public final CustomSwitchData copy(Boolean _switch) {
            return new CustomSwitchData(_switch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomSwitchData) && Intrinsics.areEqual(this._switch, ((CustomSwitchData) other)._switch);
        }

        public final Boolean getGetSwitch() {
            return this._switch;
        }

        public int hashCode() {
            Boolean bool = this._switch;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        public String toString() {
            return "CustomSwitchData(_switch=" + this._switch + ")";
        }
    }

    private final void configureVersionStatus(MyCenterBottomView view, boolean mePage) {
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TextView textView = null;
        if (Intrinsics.areEqual("en", languageChangeManager.getAppLanguage(context))) {
            TextView textView2 = this.subTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                textView2 = null;
            }
            textView2.setEms(5);
            TextView textView3 = this.subTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                textView3 = null;
            }
            textView3.setMaxLines(2);
            TextView textView4 = this.subTitle;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                textView4 = null;
            }
            textView4.setEllipsize(TextUtils.TruncateAt.END);
        }
        TextView textView5 = this.subTitle;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitle");
            textView5 = null;
        }
        textView5.setVisibility(0);
        MyCenterSetting myCenterSetting = getAcpUtils().getMyCenterSetting();
        if ((myCenterSetting != null ? myCenterSetting.getLatestAppVersionAndroid() : null) == null || myCenterSetting.getLatestAppVersionGooglePlay() == null) {
            TextView textView6 = this.subTitle;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitle");
            } else {
                textView = textView6;
            }
            textView.setVisibility(8);
            return;
        }
        if (AppVersionUtils.needToUpgradeByServiceCodeBase(view.getContext(), myCenterSetting.getLatestAppVersionAndroid(), myCenterSetting.getLatestAppVersionGooglePlay(), getAppConfig().getAppVersionCode())) {
            SharedPreferenceUtility.putBoolean(view.getContext(), APP_HAS_NEW_VERSION, true);
            TextView textView7 = this.subTitle;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                textView7 = null;
            }
            textView7.setText(view.getContext().getString(R.string.app_new_version_update));
            TextView textView8 = this.subTitle;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitle");
            } else {
                textView = textView8;
            }
            textView.setTextColor(view.getContext().getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
            return;
        }
        SharedPreferenceUtility.putBoolean(view.getContext(), APP_HAS_NEW_VERSION, false);
        if (mePage) {
            TextView textView9 = this.subTitle;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitle");
            } else {
                textView = textView9;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView10 = this.subTitle;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitle");
            textView10 = null;
        }
        textView10.setText(view.getContext().getString(R.string.app_this_is_latest_version));
        TextView textView11 = this.subTitle;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitle");
        } else {
            textView = textView11;
        }
        textView.setTextColor(view.getContext().getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_sixty));
    }

    private final void dynamicBackgroundConfiguration(MyCenterBottomView view) {
        boolean z;
        int realItemSize = StructuralCellHelperKt.getRealItemSize(this);
        LinearLayoutCompat linearLayoutCompat = null;
        if (this.haveHeader) {
            z = realItemSize == getPosotion();
            View view2 = this.dividerLine;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dividerLine");
                view2 = null;
            }
            view2.setVisibility(z ? 4 : 0);
            if (z) {
                LinearLayoutCompat linearLayoutCompat2 = this.bottomItemRootView;
                if (linearLayoutCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomItemRootView");
                } else {
                    linearLayoutCompat = linearLayoutCompat2;
                }
                linearLayoutCompat.setBackgroundResource(R.drawable.mycenter_bottom_item_last_bg);
                return;
            }
            LinearLayoutCompat linearLayoutCompat3 = this.bottomItemRootView;
            if (linearLayoutCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomItemRootView");
            } else {
                linearLayoutCompat = linearLayoutCompat3;
            }
            linearLayoutCompat.setBackgroundResource(R.drawable.mycenter_bottom_item_bg);
            return;
        }
        z = realItemSize == getPosotion() + 1;
        View view3 = this.dividerLine;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerLine");
            view3 = null;
        }
        view3.setVisibility(z ? 4 : 0);
        if (getPosotion() == 0) {
            LinearLayoutCompat linearLayoutCompat4 = this.bottomItemRootView;
            if (linearLayoutCompat4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomItemRootView");
            } else {
                linearLayoutCompat = linearLayoutCompat4;
            }
            linearLayoutCompat.setBackgroundResource(R.drawable.mycenter_list_header_bg);
            return;
        }
        if (z) {
            LinearLayoutCompat linearLayoutCompat5 = this.bottomItemRootView;
            if (linearLayoutCompat5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomItemRootView");
            } else {
                linearLayoutCompat = linearLayoutCompat5;
            }
            linearLayoutCompat.setBackgroundResource(R.drawable.mycenter_bottom_item_last_bg);
            return;
        }
        LinearLayoutCompat linearLayoutCompat6 = this.bottomItemRootView;
        if (linearLayoutCompat6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomItemRootView");
        } else {
            linearLayoutCompat = linearLayoutCompat6;
        }
        linearLayoutCompat.setBackgroundResource(R.drawable.mycenter_bottom_item_bg);
    }

    private final void init(MyCenterBottomView view) {
        List<BaseCell<? extends View>> cells;
        BaseCell<? extends View> baseCell;
        this.dividerLine = view.findViewById(R.id.dividerLine);
        this.bottomItemRootView = (LinearLayoutCompat) view.findViewById(R.id.bottomItemRootView);
        this.subTitle = (TextView) view.findViewById(R.id.bottomItemRightTextView);
        this.image = view.getImageView();
        this.title = view.getTitleTextView();
        Card cardFindCardById = getTangramEngine().findCardById(getBaseData().getParent_id());
        BaseData data = (cardFindCardById == null || (cells = cardFindCardById.getCells()) == null || (baseCell = cells.get(0)) == null) ? null : baseCell.getBaseData();
        this.haveHeader = TangramUtils.INSTANCE.isHeaderCell(data != null ? data.getStringType() : null);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final AppConfiguration getAppConfig() {
        AppConfiguration appConfiguration = this.appConfig;
        if (appConfiguration != null) {
            return appConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appConfig");
        return null;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(MyCenterBottomView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ComponentCallbacks2 application = ((Activity) context).getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.tangram_ui.di.TangramUIComponentProvider");
        ((TangramUIComponentProvider) application).getTangramUIComponent().inject(this);
        view.setOnClickListener(this);
        init(view);
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell, com.disney.wdpro.tangram.support.CellClickHandle
    public boolean onClickHandle(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        handleClickAndTrackEvents(targetView, baseData, eventType);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:55:0x0122  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(MyCenterBottomView view, BaseData baseData) {
        CustomLocalDataSource localDatasource;
        TextView textView;
        ImageView imageView;
        MyCenterBottomViewCellWrapper myCenterBottomViewCellWrapper;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        AccessibilityUtil.setAccessibilityDelegate(view, baseData.getTitle(), Button.class.getName());
        JsonElement customDataJsonElement = baseData.getCustomDataJsonElement();
        TextView textView2 = null;
        CustomSwitchData customSwitchData = (CustomSwitchData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), CustomSwitchData.class));
        JsonElement customDataJsonElement2 = baseData.getCustomDataJsonElement();
        CustomNewVersionData customNewVersionData = (CustomNewVersionData) (customDataJsonElement2 == null ? null : TangramUtils.gson.fromJson(customDataJsonElement2.toString(), CustomNewVersionData.class));
        JsonElement customDataJsonElement3 = baseData.getCustomDataJsonElement();
        CustomLocalDataSourceModel customLocalDataSourceModel = (CustomLocalDataSourceModel) (customDataJsonElement3 == null ? null : TangramUtils.gson.fromJson(customDataJsonElement3.toString(), CustomLocalDataSourceModel.class));
        if ((customSwitchData != null ? customSwitchData.getGetSwitch() : null) != null) {
            Boolean getSwitch = customSwitchData.getGetSwitch();
            Intrinsics.checkNotNull(getSwitch);
            if (getSwitch.booleanValue()) {
                TextView textView3 = this.subTitle;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                    textView3 = null;
                }
                textView3.setVisibility(0);
                LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (Intrinsics.areEqual(languageChangeManager.getAppLanguage(context), "en")) {
                    TextView textView4 = this.subTitle;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                        textView4 = null;
                    }
                    textView4.setText(view.getContext().getString(R.string.language_switch_english));
                } else {
                    TextView textView5 = this.subTitle;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                        textView5 = null;
                    }
                    textView5.setText(view.getContext().getString(R.string.language_switch_chinese));
                }
            } else {
                TextView textView6 = this.subTitle;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                    textView6 = null;
                }
                textView6.setVisibility(8);
            }
        } else {
            if ((customNewVersionData != null ? customNewVersionData.getGetNewVersion() : null) != null) {
                Boolean getNewVersion = customNewVersionData.getGetNewVersion();
                Intrinsics.checkNotNull(getNewVersion);
                if (getNewVersion.booleanValue()) {
                    configureVersionStatus(view, false);
                } else {
                    if (customLocalDataSourceModel != null) {
                        localDatasource = customLocalDataSourceModel.getLocalDatasource();
                    } else {
                        localDatasource = null;
                    }
                    if (localDatasource == null && Intrinsics.areEqual(CustomLocalDataKt.COMPONENT_ACCESSORY_LABEL, customLocalDataSourceModel.getLocalDatasource().getComponent()) && Intrinsics.areEqual(CustomLocalDataKt.DATA_SOURCE_APP_NEW_VERSION_REMINDER, customLocalDataSourceModel.getLocalDatasource().getDatasource())) {
                        configureVersionStatus(view, true);
                    } else {
                        textView = this.subTitle;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                            textView = null;
                        }
                        textView.setVisibility(8);
                    }
                }
            } else {
                if (customLocalDataSourceModel != null) {
                    localDatasource = customLocalDataSourceModel.getLocalDatasource();
                } else {
                    localDatasource = null;
                }
                if (localDatasource == null) {
                    textView = this.subTitle;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                        textView = null;
                    }
                    textView.setVisibility(8);
                } else {
                    textView = this.subTitle;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subTitle");
                        textView = null;
                    }
                    textView.setVisibility(8);
                }
            }
        }
        if (TextUtils.isEmpty(baseData.getImage())) {
            ImageView imageView2 = this.image;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            myCenterBottomViewCellWrapper = this;
        } else {
            ImageView imageView3 = this.image;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            ImageView imageView4 = this.image;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView = null;
            } else {
                imageView = imageView4;
            }
            String image = baseData.getImage();
            SimpleStyle simpleStyle = baseData.getSimpleStyle();
            myCenterBottomViewCellWrapper = this;
            StructuralCellHelperKt.setImageStyle$default(myCenterBottomViewCellWrapper, imageView, image, simpleStyle != null ? simpleStyle.getSize() : null, 10, null, 0, null, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, null);
        }
        TextView textView7 = myCenterBottomViewCellWrapper.title;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
        } else {
            textView2 = textView7;
        }
        StructuralCellHelperKt.setTitleStyle(myCenterBottomViewCellWrapper, textView2, baseData);
        myCenterBottomViewCellWrapper.dynamicBackgroundConfiguration(view);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(MyCenterBottomView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAppConfig(AppConfiguration appConfiguration) {
        Intrinsics.checkNotNullParameter(appConfiguration, "<set-?>");
        this.appConfig = appConfiguration;
    }
}
