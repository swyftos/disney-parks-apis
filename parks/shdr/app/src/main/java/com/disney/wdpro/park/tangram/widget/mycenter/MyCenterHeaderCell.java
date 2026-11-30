package com.disney.wdpro.park.tangram.widget.mycenter;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.R;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.config.model.TrackingData;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002=>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020&H\u0002J\u0018\u0010-\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0006\u0010'\u001a\u00020\u0002H\u0002J\u0018\u0010.\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020&H\u0002J\u0018\u00102\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020)H\u0002J\u001a\u00103\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\bH\u0002J\"\u00105\u001a\u0002002\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\b2\u0006\u00109\u001a\u00020\u0007H\u0016J\u0010\u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020\u0002H\u0016J\b\u0010/\u001a\u000200H\u0002J\u0010\u0010<\u001a\u0002002\u0006\u00109\u001a\u00020\u0007H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006?"}, d2 = {"Lcom/disney/wdpro/park/tangram/widget/mycenter/MyCenterHeaderCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/park/tangram/widget/mycenter/MyCenterHeaderView;", "<init>", "()V", "baseDataMap", "", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "userAvatarImageView", "Landroid/widget/ImageView;", "bgHeaderImageView", "editUserImageView", "scanImageView", "memberShipImageView", "userNameTextView", "Landroid/widget/TextView;", "userTipsTextView", "userAvatarRelativelayout", "Landroid/widget/RelativeLayout;", "userInfoLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "bgHeaderData", "bgScanData", "bgMemberShipData", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "loginAccountManager", "Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;", "getLoginAccountManager", "()Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;", "setLoginAccountManager", "(Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;)V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "initListeners", "initView", "showBgHeaderView", HybridActionConstants.ACTION_IS_LOGIN, "", "adapterHeaderAvatar", "initData", "initAccessibilityInfo", "data", "onClickHandle", "targetView", "Landroid/view/View;", "baseData", "eventType", "beforeUnBindView", "view", "isUserInfoHeaderClick", "Companion", "MyCenterHeaderStyle", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterHeaderCell extends BaseCompositeCellWrapper<MyCenterHeaderView> {
    private static final String EDIT_PROFILE_CLICK_KEY = "edit_profile_click";
    private static final float HEADER_BORDER_DP = 5.0f;
    private static final float SEGMENT_MARGIN_BOTTOM = 4.0f;

    @Inject
    public AuthenticationManager authenticationManager;
    private final Map<Integer, BaseData> baseDataMap = new LinkedHashMap();
    private BaseData bgHeaderData;
    private ImageView bgHeaderImageView;
    private BaseData bgMemberShipData;
    private BaseData bgScanData;
    private ImageView editUserImageView;

    @Inject
    public LoginAccountManager loginAccountManager;
    private ImageView memberShipImageView;
    private ImageView scanImageView;
    private ImageView userAvatarImageView;
    private RelativeLayout userAvatarRelativelayout;
    private LinearLayoutCompat userInfoLayout;
    private TextView userNameTextView;
    private TextView userTipsTextView;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/tangram/widget/mycenter/MyCenterHeaderCell$MyCenterHeaderStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginLeft", "", "getDefaultMarginLeft", "()D", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class MyCenterHeaderStyle extends Style {
        private final double defaultMarginBottom;
        private final double defaultMarginLeft;
        private final double defaultMarginRight;

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginBottom() {
            return this.defaultMarginBottom;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginLeft() {
            return this.defaultMarginLeft;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginRight() {
            return this.defaultMarginRight;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public void parseWith(SimpleStyle simpleStyle) {
            super.parseWith(simpleStyle);
        }
    }

    private final void adapterHeaderAvatar() {
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        RelativeLayout relativeLayout = this.userAvatarRelativelayout;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAvatarRelativelayout");
            relativeLayout = null;
        }
        Context context = relativeLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final int iDipToPx = densityUtils.dipToPx(context, HEADER_BORDER_DP);
        RelativeLayout relativeLayout3 = this.userAvatarRelativelayout;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAvatarRelativelayout");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.park.tangram.widget.mycenter.MyCenterHeaderCell.adapterHeaderAvatar.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Ref$IntRef ref$IntRef2 = ref$IntRef;
                RelativeLayout relativeLayout4 = null;
                if (ref$IntRef2.element != 0) {
                    RelativeLayout relativeLayout5 = this.userAvatarRelativelayout;
                    if (relativeLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userAvatarRelativelayout");
                    } else {
                        relativeLayout4 = relativeLayout5;
                    }
                    relativeLayout4.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    return;
                }
                ImageView imageView = this.userAvatarImageView;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userAvatarImageView");
                    imageView = null;
                }
                ref$IntRef2.element = imageView.getWidth() + (iDipToPx * 2);
                RelativeLayout relativeLayout6 = this.userAvatarRelativelayout;
                if (relativeLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userAvatarRelativelayout");
                    relativeLayout6 = null;
                }
                LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(relativeLayout6.getLayoutParams());
                layoutParams.setMargins(0, (-ref$IntRef.element) / 2, 0, 0);
                RelativeLayout relativeLayout7 = this.userAvatarRelativelayout;
                if (relativeLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userAvatarRelativelayout");
                } else {
                    relativeLayout4 = relativeLayout7;
                }
                relativeLayout4.setLayoutParams(layoutParams);
            }
        });
    }

    private final void initAccessibilityInfo(MyCenterHeaderView wrapperView, BaseData data) {
        ImageView imageView = null;
        if (isLogin()) {
            RelativeLayout relativeLayout = this.userAvatarRelativelayout;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userAvatarRelativelayout");
                relativeLayout = null;
            }
            AccessibilityUtil.setAccessibilityDelegate(relativeLayout, wrapperView.getContext().getString(R.string.accessibility_click_avartar_loged_in), Button.class.getName());
        } else {
            RelativeLayout relativeLayout2 = this.userAvatarRelativelayout;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userAvatarRelativelayout");
                relativeLayout2 = null;
            }
            AccessibilityUtil.setAccessibilityDelegate(relativeLayout2, wrapperView.getContext().getString(R.string.accessibility_click_avartar_not_log_in), Button.class.getName());
        }
        ImageView imageView2 = this.scanImageView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanImageView");
            imageView2 = null;
        }
        AccessibilityUtil.setAccessibilityDelegate(imageView2, wrapperView.getContext().getString(R.string.accessibility_scan_image_info), Button.class.getName());
        ImageView imageView3 = this.memberShipImageView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memberShipImageView");
        } else {
            imageView = imageView3;
        }
        handleViewForAccessibilityConfig(imageView, data);
    }

    private final void initData(MyCenterHeaderView wrapperView, SegmentBean cardData) {
        BaseData baseData;
        BaseData baseData2;
        BaseData baseData3;
        this.bgHeaderImageView = (ImageView) wrapperView.findViewById(R.id.bg_header_imageview);
        this.userAvatarImageView = (ImageView) wrapperView.findViewById(R.id.user_avatar_imageview);
        this.editUserImageView = (ImageView) wrapperView.findViewById(R.id.edit_user_imageview);
        this.scanImageView = (ImageView) wrapperView.findViewById(R.id.scan_image_view);
        this.memberShipImageView = (ImageView) wrapperView.findViewById(R.id.membership_imageview);
        this.userNameTextView = (TextView) wrapperView.findViewById(R.id.username_textview);
        this.userTipsTextView = (TextView) wrapperView.findViewById(R.id.user_tips_textview);
        this.userAvatarRelativelayout = (RelativeLayout) wrapperView.findViewById(R.id.user_avatar_relativelayout);
        this.userInfoLayout = (LinearLayoutCompat) wrapperView.findViewById(R.id.user_info_linearlayout);
        List<BaseData> items = cardData.getItems();
        if (items == null || (baseData = (BaseData) CollectionsKt.getOrNull(items, 0)) == null) {
            baseData = null;
        } else {
            this.baseDataMap.put(Integer.valueOf(R.id.scan_image_view), baseData);
        }
        this.bgScanData = baseData;
        List<BaseData> items2 = cardData.getItems();
        if (items2 == null || (baseData2 = (BaseData) CollectionsKt.getOrNull(items2, 1)) == null) {
            baseData2 = null;
        } else {
            LinearLayoutCompat linearLayoutCompat = this.userInfoLayout;
            if (linearLayoutCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userInfoLayout");
                linearLayoutCompat = null;
            }
            linearLayoutCompat.setContentDescription(baseData2.getTitle() + baseData2.getSubTitle());
        }
        this.bgHeaderData = baseData2;
        List<BaseData> items3 = cardData.getItems();
        if (items3 == null || (baseData3 = (BaseData) CollectionsKt.getOrNull(items3, 2)) == null) {
            baseData3 = null;
        } else {
            this.baseDataMap.put(Integer.valueOf(R.id.membership_imageview), baseData3);
        }
        this.bgMemberShipData = baseData3;
        List<BaseData> items4 = cardData.getItems();
        initAccessibilityInfo(wrapperView, items4 != null ? (BaseData) CollectionsKt.getOrNull(items4, 2) : null);
        this.baseDataMap.put(Integer.valueOf(R.id.bg_header_imageview), cardData);
        this.baseDataMap.put(Integer.valueOf(R.id.user_avatar_relativelayout), cardData);
        this.baseDataMap.put(Integer.valueOf(R.id.user_info_linearlayout), cardData);
    }

    private final void initListeners() {
        RelativeLayout relativeLayout = this.userAvatarRelativelayout;
        ImageView imageView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAvatarRelativelayout");
            relativeLayout = null;
        }
        setOnClickListener(relativeLayout, R.id.user_avatar_relativelayout);
        ImageView imageView2 = this.bgHeaderImageView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgHeaderImageView");
            imageView2 = null;
        }
        setOnClickListener(imageView2, R.id.bg_header_imageview);
        LinearLayoutCompat linearLayoutCompat = this.userInfoLayout;
        if (linearLayoutCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userInfoLayout");
            linearLayoutCompat = null;
        }
        setOnClickListener(linearLayoutCompat, R.id.user_info_linearlayout);
        ImageView imageView3 = this.scanImageView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanImageView");
            imageView3 = null;
        }
        setOnClickListener(imageView3, R.id.scan_image_view);
        ImageView imageView4 = this.memberShipImageView;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memberShipImageView");
        } else {
            imageView = imageView4;
        }
        setOnClickListener(imageView, R.id.membership_imageview);
    }

    private final void initView(SegmentBean cardData, MyCenterHeaderView wrapperView) {
        BaseData baseData;
        String image;
        SimpleStyle simpleStyle;
        SimpleStyle simpleStyle2;
        SimpleStyle simpleStyle3;
        LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(wrapperView.getLayoutParams());
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context = wrapperView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.setMargins(0, 0, 0, densityUtils.dipToPx(context, 4.0f));
        wrapperView.setLayoutParams(layoutParams);
        ImageView imageView = this.userAvatarImageView;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAvatarImageView");
            imageView = null;
        }
        BaseData baseData2 = this.bgHeaderData;
        String image2 = baseData2 != null ? baseData2.getImage() : null;
        BaseData baseData3 = this.bgHeaderData;
        StructuralCellHelperKt.setImageStyle$default(this, imageView, image2, (baseData3 == null || (simpleStyle3 = baseData3.getSimpleStyle()) == null) ? null : simpleStyle3.getSize(), 0, null, 0, null, 120, null);
        ImageView imageView3 = this.scanImageView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanImageView");
            imageView3 = null;
        }
        BaseData baseData4 = this.bgScanData;
        String image3 = baseData4 != null ? baseData4.getImage() : null;
        BaseData baseData5 = this.bgScanData;
        StructuralCellHelperKt.setImageStyle$default(this, imageView3, image3, (baseData5 == null || (simpleStyle2 = baseData5.getSimpleStyle()) == null) ? null : simpleStyle2.getSize(), 0, null, 0, null, 120, null);
        ImageView imageView4 = this.memberShipImageView;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memberShipImageView");
            imageView4 = null;
        }
        BaseData baseData6 = this.bgMemberShipData;
        String image4 = baseData6 != null ? baseData6.getImage() : null;
        BaseData baseData7 = this.bgMemberShipData;
        StructuralCellHelperKt.setImageStyle$default(this, imageView4, image4, (baseData7 == null || (simpleStyle = baseData7.getSimpleStyle()) == null) ? null : simpleStyle.getSize(), 0, null, 0, null, 120, null);
        BaseData baseData8 = this.bgHeaderData;
        if (baseData8 != null) {
            TextView textView = this.userNameTextView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userNameTextView");
                textView = null;
            }
            StructuralCellHelperKt.setTitleStyle(this, textView, baseData8);
            TextView textView2 = this.userTipsTextView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userTipsTextView");
                textView2 = null;
            }
            StructuralCellHelperKt.setSubTitleStyle(this, textView2, baseData8);
        }
        TextView textView3 = this.userNameTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userNameTextView");
            textView3 = null;
        }
        TextPaint paint = textView3.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        if (isLogin()) {
            ImageView imageView5 = this.editUserImageView;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editUserImageView");
                imageView5 = null;
            }
            imageView5.setVisibility(0);
            showBgHeaderView(wrapperView, true);
            ImageView imageView6 = this.memberShipImageView;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("memberShipImageView");
                imageView6 = null;
            }
            imageView6.setVisibility((!getLoginAccountManager().getMemberStatus().booleanValue() || (baseData = this.bgMemberShipData) == null || (image = baseData.getImage()) == null || image.length() <= 0) ? 8 : 0);
        } else {
            ImageView imageView7 = this.editUserImageView;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editUserImageView");
                imageView7 = null;
            }
            imageView7.setVisibility(8);
            ImageView imageView8 = this.memberShipImageView;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("memberShipImageView");
                imageView8 = null;
            }
            imageView8.setVisibility(8);
            showBgHeaderView(wrapperView, false);
        }
        BaseData baseData9 = this.bgHeaderData;
        String image5 = baseData9 != null ? baseData9.getImage() : null;
        getLoginAccountManager().updateAvatar(image5);
        RequestBuilder<Drawable> requestBuilderApply = Glide.with(wrapperView.getContext()).load(image5).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop())).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(com.disney.wdpro.support.R.drawable.mickeydefault)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(com.disney.wdpro.support.R.drawable.mickeydefault));
        ImageView imageView9 = this.userAvatarImageView;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAvatarImageView");
        } else {
            imageView2 = imageView9;
        }
        requestBuilderApply.into(imageView2);
        adapterHeaderAvatar();
    }

    private final boolean isLogin() {
        return !TextUtils.isEmpty(getAuthenticationManager().getUserSwid());
    }

    private final boolean isUserInfoHeaderClick(int eventType) {
        return eventType == R.id.bg_header_imageview || eventType == R.id.user_avatar_relativelayout || eventType == R.id.user_info_linearlayout;
    }

    private final void showBgHeaderView(MyCenterHeaderView wrapperView, boolean isLogin) {
        int i = isLogin ? R.drawable.bg_mycenter_login : R.drawable.bg_mycenter_not_login;
        RequestManager requestManagerWith = Glide.with(wrapperView.getContext());
        BaseData baseData = this.bgHeaderData;
        ImageView imageView = null;
        RequestBuilder<Drawable> requestBuilderApply = requestManagerWith.load(baseData != null ? baseData.getBackground() : null).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(i)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(i));
        ImageView imageView2 = this.bgHeaderImageView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgHeaderImageView");
        } else {
            imageView = imageView2;
        }
        requestBuilderApply.into(imageView);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void beforeUnBindView(MyCenterHeaderView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.beforeUnBindView(view);
        this.baseDataMap.clear();
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new MyCenterHeaderStyle();
    }

    public final LoginAccountManager getLoginAccountManager() {
        LoginAccountManager loginAccountManager = this.loginAccountManager;
        if (loginAccountManager != null) {
            return loginAccountManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loginAccountManager");
        return null;
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(MyCenterHeaderView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Context context = wrapperView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ComponentCallbacks2 application = ((Activity) context).getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ((ParkLibComponentProvider) application).getParkLibComponent().inject(this);
        initData(wrapperView, cardData);
        initView(cardData, wrapperView);
        initListeners();
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell, com.disney.wdpro.tangram.support.CellClickHandle
    public boolean onClickHandle(View targetView, BaseData baseData, int eventType) {
        TrackingData trackingData;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        BaseData baseData2 = this.baseDataMap.get(Integer.valueOf(eventType));
        if (baseData2 == null) {
            return false;
        }
        if (isUserInfoHeaderClick(eventType) && isLogin() && (trackingData = baseData2.getTrackingData()) != null) {
            trackingData.setClickEvent(EDIT_PROFILE_CLICK_KEY);
        }
        handleClickAndTrackEvents(targetView, baseData2, eventType);
        return true;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setLoginAccountManager(LoginAccountManager loginAccountManager) {
        Intrinsics.checkNotNullParameter(loginAccountManager, "<set-?>");
        this.loginAccountManager = loginAccountManager;
    }
}
