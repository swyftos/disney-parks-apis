package com.go.disney.disneycruise.sdui.model;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BiteSizeRoundedCardRM;
import com.go.disney.disneycruise.common.adapter.BiteSizeSquaredCardRM;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewRM;
import com.go.disney.disneycruise.common.adapter.CardCarouselRM;
import com.go.disney.disneycruise.common.adapter.CategorySeeAllRM;
import com.go.disney.disneycruise.common.adapter.CenteredTitleTextRM;
import com.go.disney.disneycruise.common.adapter.CommonGridRM;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorFixedSpacingRM;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorRM;
import com.go.disney.disneycruise.common.adapter.CommonImageViewRM;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewRM;
import com.go.disney.disneycruise.common.adapter.ContentHeaderRM;
import com.go.disney.disneycruise.common.adapter.CountdownCardRM;
import com.go.disney.disneycruise.common.adapter.FeaturedContentCardRM;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaRM;
import com.go.disney.disneycruise.common.adapter.GalleryPreviewRM;
import com.go.disney.disneycruise.common.adapter.GroupedListRM;
import com.go.disney.disneycruise.common.adapter.Header360RM;
import com.go.disney.disneycruise.common.adapter.IconTextRM;
import com.go.disney.disneycruise.common.adapter.InlineMediaRM;
import com.go.disney.disneycruise.common.adapter.InlineVideoPlayerRM;
import com.go.disney.disneycruise.common.adapter.InlineVideoPlayerWithPaddingRM;
import com.go.disney.disneycruise.common.adapter.ListItemCtaRM;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.adapter.MusterDrillCardRM;
import com.go.disney.disneycruise.common.adapter.MusterDrillTitleStatusDescriptionRM;
import com.go.disney.disneycruise.common.adapter.MusterMoreInfoRM;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardRM;
import com.go.disney.disneycruise.common.adapter.NavigationButtonRM;
import com.go.disney.disneycruise.common.adapter.QuoteRM;
import com.go.disney.disneycruise.common.adapter.ReadMoreRichTextRM;
import com.go.disney.disneycruise.common.adapter.RichTextViewRM;
import com.go.disney.disneycruise.common.adapter.RoundedButtonRM;
import com.go.disney.disneycruise.common.adapter.RoundedCardWithCTARM;
import com.go.disney.disneycruise.common.adapter.SeparatorRM;
import com.go.disney.disneycruise.common.adapter.SmallCardRM;
import com.go.disney.disneycruise.common.adapter.SquaredCardWithCTAsRM;
import com.go.disney.disneycruise.common.adapter.TitleBodyButtonMBleM;
import com.go.disney.disneycruise.common.adapter.TitleBodyButtonRM;
import com.go.disney.disneycruise.common.adapter.TitleBulletListRM;
import com.go.disney.disneycruise.common.adapter.TitleRM;
import com.go.disney.disneycruise.common.adapter.VideoHeaderRM;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.MessageWithIconViewState;
import com.go.disney.disneycruise.common.model.MusterDrillCardModel;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template205;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template30;
import com.go.disney.disneycruise.common.model.sdui.templates.Template300;
import com.go.disney.disneycruise.common.model.sdui.templates.Template301;
import com.go.disney.disneycruise.common.model.sdui.templates.Template302;
import com.go.disney.disneycruise.common.model.sdui.templates.Template303;
import com.go.disney.disneycruise.common.model.sdui.templates.Template304;
import com.go.disney.disneycruise.common.model.sdui.templates.Template313;
import com.go.disney.disneycruise.common.model.sdui.templates.Template400;
import com.go.disney.disneycruise.common.model.sdui.templates.Template401;
import com.go.disney.disneycruise.common.model.sdui.templates.Template402;
import com.go.disney.disneycruise.common.model.sdui.templates.Template403;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template418;
import com.go.disney.disneycruise.common.model.sdui.templates.Template419;
import com.go.disney.disneycruise.common.model.sdui.templates.Template421;
import com.go.disney.disneycruise.common.model.sdui.templates.Template422;
import com.go.disney.disneycruise.common.model.sdui.templates.Template423;
import com.go.disney.disneycruise.common.model.sdui.templates.Template424;
import com.go.disney.disneycruise.common.model.sdui.templates.Template425;
import com.go.disney.disneycruise.common.model.sdui.templates.Template426;
import com.go.disney.disneycruise.common.model.sdui.templates.Template427;
import com.go.disney.disneycruise.common.model.sdui.templates.Template428;
import com.go.disney.disneycruise.common.model.sdui.templates.Template429;
import com.go.disney.disneycruise.common.model.sdui.templates.Template430;
import com.go.disney.disneycruise.common.model.sdui.templates.Template431;
import com.go.disney.disneycruise.common.model.sdui.templates.Template432;
import com.go.disney.disneycruise.common.model.sdui.templates.Template434;
import com.go.disney.disneycruise.common.model.sdui.templates.Template435;
import com.go.disney.disneycruise.common.model.sdui.templates.Template437;
import com.go.disney.disneycruise.common.model.sdui.templates.Template438;
import com.go.disney.disneycruise.common.model.sdui.templates.Template439;
import com.go.disney.disneycruise.common.model.sdui.templates.Template440;
import com.go.disney.disneycruise.common.model.sdui.templates.Template441;
import com.go.disney.disneycruise.common.model.sdui.templates.Template451;
import com.go.disney.disneycruise.common.model.sdui.templates.Template452;
import com.go.disney.disneycruise.common.model.sdui.templates.Template453;
import com.go.disney.disneycruise.common.model.sdui.templates.Template454;
import com.go.disney.disneycruise.common.model.sdui.templates.Template455;
import com.go.disney.disneycruise.common.model.sdui.templates.Template456;
import com.go.disney.disneycruise.common.model.sdui.templates.Template457;
import com.go.disney.disneycruise.common.model.sdui.templates.Template6;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GenericSectionsMapperUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0006¢\u0006\u0004\b\u0002\u0010\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\b¢\u0006\u0004\b\u0002\u0010\t\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\n¢\u0006\u0004\b\u0002\u0010\u000b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\f¢\u0006\u0004\b\u0002\u0010\r\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u000e¢\u0006\u0004\b\u0002\u0010\u000f\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0010¢\u0006\u0004\b\u0002\u0010\u0011\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0012¢\u0006\u0004\b\u0002\u0010\u0013\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0014¢\u0006\u0004\b\u0002\u0010\u0015\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0016¢\u0006\u0004\b\u0002\u0010\u0017\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0018¢\u0006\u0004\b\u0002\u0010\u0019\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u001a¢\u0006\u0004\b\u0002\u0010\u001b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u001c¢\u0006\u0004\b\u0002\u0010\u001d\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u001e¢\u0006\u0004\b\u0002\u0010\u001f\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020 ¢\u0006\u0004\b\u0002\u0010!\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\"¢\u0006\u0004\b\u0002\u0010#\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020$¢\u0006\u0004\b\u0002\u0010%\u001a\u0017\u0010(\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020*¢\u0006\u0004\b\u0002\u0010+\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020,¢\u0006\u0004\b\u0002\u0010-\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020.¢\u0006\u0004\b\u0002\u0010/\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u000200¢\u0006\u0004\b\u0002\u00101\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u000202¢\u0006\u0004\b\u0002\u00103\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u000204¢\u0006\u0004\b\u0002\u00105\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u000206¢\u0006\u0004\b\u0002\u00107\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u000208¢\u0006\u0004\b\u0002\u00109\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020:¢\u0006\u0004\b\u0002\u0010;\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020<¢\u0006\u0004\b\u0002\u0010=\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020>¢\u0006\u0004\b\u0002\u0010?\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020@¢\u0006\u0004\b\u0002\u0010A\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020B¢\u0006\u0004\b\u0002\u0010C\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020D¢\u0006\u0004\b\u0002\u0010E\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020F¢\u0006\u0004\b\u0002\u0010G\u001a\u0011\u0010I\u001a\u00020H*\u00020F¢\u0006\u0004\bI\u0010J\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020K¢\u0006\u0004\b\u0002\u0010L\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020M¢\u0006\u0004\b\u0002\u0010N\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020O¢\u0006\u0004\b\u0002\u0010P\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020Q¢\u0006\u0004\b\u0002\u0010R\u001a\u0011\u0010\u0002\u001a\u00020T*\u00020S¢\u0006\u0004\b\u0002\u0010U\u001a\u0011\u0010W\u001a\u00020V*\u00020S¢\u0006\u0004\bW\u0010X\u001a\u0013\u0010I\u001a\u00020V*\u00020SH\u0007¢\u0006\u0004\bI\u0010X\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020Y¢\u0006\u0004\b\u0002\u0010Z\u001a\u0019\u0010^\u001a\u00020]2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0002¢\u0006\u0004\b^\u0010_\u001a\u0019\u0010c\u001a\u0004\u0018\u00010b2\b\u0010a\u001a\u0004\u0018\u00010`¢\u0006\u0004\bc\u0010d\u001a\u0015\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020b¢\u0006\u0004\bg\u0010h\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020i¢\u0006\u0004\b\u0002\u0010j\u001a\u0011\u0010l\u001a\u00020\u0001*\u00020k¢\u0006\u0004\bl\u0010m\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020n¢\u0006\u0004\b\u0002\u0010o\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020p¢\u0006\u0004\b\u0002\u0010q¨\u0006r"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template30;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "toRM", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template30;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template300;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template300;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template301;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template301;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template302;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template302;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template303;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template303;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template304;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template304;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template313;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template313;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "(Lcom/go/disney/disneycruise/common/model/sdui/Media;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template400;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template400;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template402;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template402;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template403;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template403;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template452;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template452;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template457;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template457;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template418;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template418;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template427;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template427;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template419;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template419;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template421;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template421;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/adapter/MessageWithIconViewRM;", "rm", "buildTemplate421", "(Lcom/go/disney/disneycruise/common/adapter/MessageWithIconViewRM;)Lcom/go/disney/disneycruise/common/model/sdui/templates/Template421;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template422;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template422;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template423;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template423;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template424;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template424;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template425;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template425;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template426;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template426;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template429;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template429;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template430;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template430;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template432;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template432;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template434;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template434;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template435;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template435;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template437;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template437;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template438;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template438;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template440;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template440;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template441;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template441;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/adapter/TitleBodyButtonMBleM;", "toModel", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template441;)Lcom/go/disney/disneycruise/common/adapter/TitleBodyButtonMBleM;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template451;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template451;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template455;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template455;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template456;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template456;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template428;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template428;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "Lcom/go/disney/disneycruise/common/adapter/RoundedButtonRM;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;)Lcom/go/disney/disneycruise/common/adapter/RoundedButtonRM;", "Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "getRoundedButtonModel", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;)Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template205;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template205;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "theme", "Lcom/go/disney/disneycruise/common/model/RoundedButtonTheme;", "getRoundedButtonThemeFromString", "(Ljava/lang/String;)Lcom/go/disney/disneycruise/common/model/RoundedButtonTheme;", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "buildActionEvent", "(Lcom/go/disney/disneycruise/common/model/sdui/Template414;)Lcom/go/disney/disneycruise/common/model/ActionEvent;", "actionEvent", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "buildTemplate415", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template401;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template401;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template453;", "toRm", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template453;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template454;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template454;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template6;", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template6;)Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nGenericSectionsMapperUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericSectionsMapperUtils.kt\ncom/go/disney/disneycruise/sdui/model/GenericSectionsMapperUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,588:1\n1557#2:589\n1628#2,3:590\n1557#2:593\n1628#2,3:594\n1557#2:597\n1628#2,3:598\n1557#2:602\n1628#2,3:603\n1557#2:606\n1628#2,3:607\n1#3:601\n*S KotlinDebug\n*F\n+ 1 GenericSectionsMapperUtils.kt\ncom/go/disney/disneycruise/sdui/model/GenericSectionsMapperUtilsKt\n*L\n98#1:589\n98#1:590,3\n252#1:593\n252#1:594,3\n271#1:597\n271#1:598,3\n526#1:602\n526#1:603,3\n578#1:606\n578#1:607,3\n*E\n"})
public final class GenericSectionsMapperUtilsKt {
    public static final RecyclerViewType toRM(Template30 template30) {
        Intrinsics.checkNotNullParameter(template30, "<this>");
        Media media = template30.getMedia();
        if (media != null) {
            return toRM(media);
        }
        return null;
    }

    public static final RecyclerViewType toRM(Template210 template210) {
        Intrinsics.checkNotNullParameter(template210, "<this>");
        Media media = template210.getMedia();
        if (media != null) {
            return toRM(media);
        }
        return null;
    }

    public static final RecyclerViewType toRM(Template300 template300) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(template300, "<this>");
        List<RecyclerViewType> listMapTemplatesListIntoRmsList = GenericSectionsMapper.mapTemplatesListIntoRmsList(template300.getItems(), template300.getSeparator());
        Integer columns = template300.getColumns();
        if ((columns != null ? columns.intValue() : 0) <= 0) {
            iIntValue = 1;
        } else {
            Integer columns2 = template300.getColumns();
            iIntValue = columns2 != null ? columns2.intValue() : 0;
        }
        String backgroundColor = template300.getBackgroundColor();
        Integer spacing = template300.getSpacing();
        int iIntValue2 = spacing != null ? spacing.intValue() : 0;
        Integer horizontalPadding = template300.getHorizontalPadding();
        Integer numValueOf = Integer.valueOf(horizontalPadding != null ? horizontalPadding.intValue() : 0);
        Integer verticalPadding = template300.getVerticalPadding();
        return new CommonGridRM(listMapTemplatesListIntoRmsList, iIntValue, backgroundColor, iIntValue2, numValueOf, Integer.valueOf(verticalPadding != null ? verticalPadding.intValue() : 0));
    }

    public static final RecyclerViewType toRM(Template301 template301) {
        Intrinsics.checkNotNullParameter(template301, "<this>");
        String icon = template301.getIcon();
        String hexIcon = icon != null ? StringUtils.toHexIcon(icon) : null;
        String str = hexIcon == null ? "" : hexIcon;
        String title = template301.getTitle();
        return new FeaturedListItemCtaRM(str, title == null ? "" : title, template301.getRoute(), null, template301.getAccessibilityDescription(), template301.getAction(), 8, null);
    }

    public static final RecyclerViewType toRM(Template302 template302) {
        Intrinsics.checkNotNullParameter(template302, "<this>");
        String icon = template302.getIcon();
        String hexIcon = icon != null ? StringUtils.toHexIcon(icon) : null;
        String str = hexIcon == null ? "" : hexIcon;
        String title = template302.getTitle();
        return new ListItemCtaRM(str, title == null ? "" : title, template302.getRoute(), template302.getAccessibilityDescription(), template302.getAction(), null, null, null, null, false, null, null, template302.getTheme(), null, 12256, null);
    }

    public static final RecyclerViewType toRM(Template303 template303) {
        Intrinsics.checkNotNullParameter(template303, "<this>");
        return new CommonHorizontalSeparatorRM(template303.getBackgroundColor(), null, 2, null);
    }

    public static final RecyclerViewType toRM(Template304 template304) {
        Intrinsics.checkNotNullParameter(template304, "<this>");
        String icon = template304.getIcon();
        String hexIcon = icon != null ? StringUtils.toHexIcon(icon) : null;
        String str = hexIcon == null ? "" : hexIcon;
        String title = template304.getTitle();
        return new ListItemCtaRM(str, title == null ? "" : title, null, template304.getAccessibilityLabel(), template304.getAction(), null, null, null, null, false, null, null, null, Boolean.TRUE, 8164, null);
    }

    public static final RecyclerViewType toRM(Template313 template313) {
        Intrinsics.checkNotNullParameter(template313, "<this>");
        return new CommonHorizontalSeparatorFixedSpacingRM(template313.getBackgroundColor());
    }

    public static final RecyclerViewType toRM(Media media) {
        Intrinsics.checkNotNullParameter(media, "<this>");
        if (StringsKt.equals(media.getMediaType(), "lottie", true)) {
            return new CommonLottieViewRM(null, media.getAccessibilityDescription(), false, media.getMediaPath(), R$drawable.ship_placeholder_4_by_3, null, 37, null);
        }
        return new CommonImageViewRM(null, null, null, null, ImageView.ScaleType.CENTER_CROP, -1, Integer.valueOf(R$dimen.height0), null, null, null, media.getMediaPath(), "4:3", media.getAccessibilityDescription(), 911, null);
    }

    public static final RecyclerViewType toRM(Template400 template400) {
        Intrinsics.checkNotNullParameter(template400, "<this>");
        Media media = template400.getMedia();
        RecyclerViewType rm = media != null ? toRM(media) : null;
        if (rm instanceof CommonImageViewRM) {
            ((CommonImageViewRM) rm).setHeight(-2);
        }
        String title = template400.getTitle();
        if (title == null) {
            title = "";
        }
        String accessibilityTitle = template400.getAccessibilityTitle();
        if (accessibilityTitle == null) {
            accessibilityTitle = "";
        }
        String statusText = template400.getStatusText();
        if (statusText == null) {
            statusText = "";
        }
        String assemblyStationCode = template400.getAssemblyStationCode();
        if (assemblyStationCode == null) {
            assemblyStationCode = "";
        }
        String accessibilityStatusText = template400.getAccessibilityStatusText();
        if (accessibilityStatusText == null) {
            accessibilityStatusText = "";
        }
        String statusIcon = template400.getStatusIcon();
        if (statusIcon == null) {
            statusIcon = "";
        }
        String statusIconColor = template400.getStatusIconColor();
        String str = statusIconColor != null ? statusIconColor : "";
        ActionEvent actionEventBuildActionEvent = buildActionEvent(template400.getAction());
        Template203 mainCta = template400.getMainCta();
        return new MusterDrillCardRM(new MusterDrillCardModel(rm, title, accessibilityTitle, statusText, assemblyStationCode, accessibilityStatusText, statusIcon, str, actionEventBuildActionEvent, mainCta != null ? toRM(mainCta) : null));
    }

    public static final RecyclerViewType toRM(Template402 template402) {
        Intrinsics.checkNotNullParameter(template402, "<this>");
        String title = template402.getTitle();
        String description = template402.getDescription();
        String stationCode = template402.getStationCode();
        if (stationCode == null) {
            stationCode = "";
        }
        return new MusterStationDescriptionCardRM(title, description, stationCode, template402.getAccessibilityDescription(), buildActionEvent(template402.getAction()));
    }

    public static final RecyclerViewType toRM(Template403 template403) {
        Intrinsics.checkNotNullParameter(template403, "<this>");
        Media media = template403.getMedia();
        String mediaType = media != null ? media.getMediaType() : null;
        Media media2 = template403.getMedia();
        String mediaPath = media2 != null ? media2.getMediaPath() : null;
        Media media3 = template403.getMedia();
        String previewPath = media3 != null ? media3.getPreviewPath() : null;
        Media media4 = template403.getMedia();
        return new InlineVideoPlayerRM(mediaType, mediaPath, previewPath, media4 != null ? media4.getAccessibilityDescription() : null, buildActionEvent(template403.getAction()), R$drawable.ship_placeholder_4_by_3);
    }

    public static final RecyclerViewType toRM(Template452 template452) {
        Intrinsics.checkNotNullParameter(template452, "<this>");
        return new BiteSizeRoundedCardRM(template452);
    }

    public static final RecyclerViewType toRM(Template457 template457) {
        Intrinsics.checkNotNullParameter(template457, "<this>");
        Media media = template457.getMedia();
        String mediaType = media != null ? media.getMediaType() : null;
        Media media2 = template457.getMedia();
        String mediaPath = media2 != null ? media2.getMediaPath() : null;
        Media media3 = template457.getMedia();
        String previewPath = media3 != null ? media3.getPreviewPath() : null;
        Media media4 = template457.getMedia();
        return new InlineVideoPlayerWithPaddingRM(mediaType, mediaPath, previewPath, media4 != null ? media4.getAccessibilityDescription() : null, buildActionEvent(template457.getAction()), R$drawable.ship_placeholder_4_by_3);
    }

    public static final RecyclerViewType toRM(Template418 template418) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(template418, "<this>");
        String title = template418.getTitle();
        String accessibilityTitle = template418.getAccessibilityTitle();
        String subtitle = template418.getSubtitle();
        String accessibilitySubtitle = template418.getAccessibilitySubtitle();
        List<Template418.Description> descriptions = template418.getDescriptions();
        if (descriptions != null) {
            List<Template418.Description> list = descriptions;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Template418.Description description : list) {
                arrayList.add(new MusterMoreInfoRM.Description(description.getText(), description.getAccessibilityText()));
            }
        } else {
            arrayList = null;
        }
        return new MusterMoreInfoRM(title, accessibilityTitle, subtitle, accessibilitySubtitle, arrayList);
    }

    public static final RecyclerViewType toRM(Template427 template427) {
        Intrinsics.checkNotNullParameter(template427, "<this>");
        return new CardCarouselRM(template427.getCarouselCards());
    }

    public static final RecyclerViewType toRM(Template419 template419) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(template419, "<this>");
        String title = template419.getTitle();
        String accessibilityTitle = template419.getAccessibilityTitle();
        List<Template419.Description> descriptions = template419.getDescriptions();
        if (descriptions != null) {
            List<Template419.Description> list = descriptions;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Template419.Description description : list) {
                arrayList.add(new TitleBulletListRM.Description(description.getText(), description.getAccessibilityText()));
            }
        } else {
            arrayList = null;
        }
        return new TitleBulletListRM(title, accessibilityTitle, arrayList);
    }

    public static final RecyclerViewType toRM(Template421 template421) {
        Intrinsics.checkNotNullParameter(template421, "<this>");
        return new MessageWithIconViewRM(new MessageWithIcon(template421.getText(), template421.getIcon(), template421.getAccessibilityText(), template421.getTopMargin(), null, null, null, template421.getIconSize(), Integer.valueOf(R$color.polaris_inactive_teal), null, 624, null));
    }

    public static final Template421 buildTemplate421(MessageWithIconViewRM messageWithIconViewRM) {
        Intrinsics.checkNotNullParameter(messageWithIconViewRM, "rm");
        MessageWithIconViewState messageWithIconViewState = messageWithIconViewRM.getMessageWithIconViewState();
        MessageWithIcon messageWithIcon = messageWithIconViewState instanceof MessageWithIcon ? (MessageWithIcon) messageWithIconViewState : null;
        if (messageWithIcon == null) {
            return null;
        }
        Template421 template421 = new Template421(messageWithIcon.getIconText(), messageWithIcon.getIconSize(), messageWithIcon.getMessageText(), messageWithIcon.getMessageContentDescription(), messageWithIcon.getTopMargin());
        template421.setCode("00000421");
        return template421;
    }

    public static final RecyclerViewType toRM(Template422 template422) {
        Intrinsics.checkNotNullParameter(template422, "<this>");
        Media media = template422.getMedia();
        String mediaType = media != null ? media.getMediaType() : null;
        Media media2 = template422.getMedia();
        String mediaPath = media2 != null ? media2.getMediaPath() : null;
        Media media3 = template422.getMedia();
        String previewPath = media3 != null ? media3.getPreviewPath() : null;
        Media media4 = template422.getMedia();
        return new VideoHeaderRM(mediaType, mediaPath, previewPath, media4 != null ? media4.getAccessibilityDescription() : null, buildActionEvent(template422.getAction()), R$drawable.ship_placeholder_4_by_3);
    }

    public static final RecyclerViewType toRM(Template423 template423) {
        Intrinsics.checkNotNullParameter(template423, "<this>");
        return new ContentHeaderRM(template423.getCategoryTag(), template423.getAccessibilityCategoryTag(), template423.getTitle(), template423.getAccessibilityTitle(), template423.getSubtitle(), template423.getAccessibilitySubtitle(), template423.getBody(), template423.getAccessibilityBody());
    }

    public static final RecyclerViewType toRM(Template424 template424) {
        Intrinsics.checkNotNullParameter(template424, "<this>");
        return new QuoteRM(template424.getText(), template424.getAccessibilityText(), template424.getTheme());
    }

    public static final RecyclerViewType toRM(Template425 template425) {
        Intrinsics.checkNotNullParameter(template425, "<this>");
        Media media = template425.getMedia();
        String mediaType = media != null ? media.getMediaType() : null;
        Media media2 = template425.getMedia();
        String mediaPath = media2 != null ? media2.getMediaPath() : null;
        Media media3 = template425.getMedia();
        String previewPath = media3 != null ? media3.getPreviewPath() : null;
        Media media4 = template425.getMedia();
        return new Header360RM(mediaType, mediaPath, previewPath, media4 != null ? media4.getAccessibilityDescription() : null, buildActionEvent(template425.getAction()), template425.getLabel(), template425.getAccessibilityLabel(), template425.getExitAnalytics(), R$drawable.ship_placeholder_4_by_3);
    }

    public static final RecyclerViewType toRM(Template426 template426) {
        Intrinsics.checkNotNullParameter(template426, "<this>");
        return new GalleryPreviewRM(template426.getPrimaryMedia(), template426.getSecondaryMedia(), template426.getLabel(), template426.getLabelAccessibility(), template426.getGallery(), buildActionEvent(template426.getAction()));
    }

    public static final RecyclerViewType toRM(Template431 template431) {
        Intrinsics.checkNotNullParameter(template431, "<this>");
        return new RichTextViewRM(template431.getText(), Integer.valueOf(R.dimen.margin_normal), Integer.valueOf(R.dimen.margin_normal), Integer.valueOf(R.dimen.margin_normal), null, 16, null);
    }

    public static final RecyclerViewType toRM(Template429 template429) {
        Intrinsics.checkNotNullParameter(template429, "<this>");
        String title = template429.getTitle();
        Template439 link = template429.getLink();
        String text = link != null ? link.getText() : null;
        Template439 link2 = template429.getLink();
        String accessibilityText = link2 != null ? link2.getAccessibilityText() : null;
        String accessibilityTitle = template429.getAccessibilityTitle();
        Template439 link3 = template429.getLink();
        return new CategorySeeAllRM(title, text, accessibilityText, accessibilityTitle, buildActionEvent(link3 != null ? link3.getAction() : null), template429.getMarginBottom());
    }

    public static final RecyclerViewType toRM(Template430 template430) {
        Intrinsics.checkNotNullParameter(template430, "<this>");
        return new TitleRM(template430.getTheme(), template430.getTitle(), template430.getAccessibilityTitle(), template430.getPaddingTop(), template430.getPaddingStart());
    }

    public static final RecyclerViewType toRM(Template432 template432) {
        Intrinsics.checkNotNullParameter(template432, "<this>");
        return new SmallCardRM(template432.getTag(), template432.getAccessibilityTag(), template432.getTitle(), template432.getAccessibilityTitle(), template432.getMedia(), buildActionEvent(template432.getAction()));
    }

    public static final RecyclerViewType toRM(Template434 template434) {
        Intrinsics.checkNotNullParameter(template434, "<this>");
        return new NavigationButtonRM(template434.getTitle(), buildActionEvent(template434.getAction()), template434.getNavItems());
    }

    public static final RecyclerViewType toRM(Template435 template435) {
        Intrinsics.checkNotNullParameter(template435, "<this>");
        return new ReadMoreRichTextRM(template435.getPreviewContent(), template435.getFullContent(), template435.getExpandLabel(), template435.getAccessibilityExpandLabel(), buildActionEvent(template435.getAction()));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    public static final RecyclerViewType toRM(Template437 template437) {
        int iIntValue;
        int iIntValue2;
        int i;
        Integer leftPadding;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(template437, "<this>");
        String theme = template437.getTheme();
        Integer bottomPadding = template437.getBottomPadding();
        if (bottomPadding != null) {
            iIntValue = bottomPadding.intValue();
        } else {
            String theme2 = template437.getTheme();
            iIntValue = (theme2 == null || !theme2.equals("white")) ? 16 : 0;
        }
        Integer topPadding = template437.getTopPadding();
        if (topPadding == null) {
            String theme3 = template437.getTheme();
            if (theme3 == null || !theme3.equals("white")) {
                iIntValue2 = 24;
            } else {
                i = 0;
            }
            leftPadding = template437.getLeftPadding();
            if (leftPadding != null) {
                iIntValue3 = leftPadding.intValue();
            } else {
                iIntValue3 = 0;
            }
            Integer rightPadding = template437.getRightPadding();
            return new SeparatorRM(theme, i, iIntValue, rightPadding != null ? rightPadding.intValue() : 0, iIntValue3);
        }
        iIntValue2 = topPadding.intValue();
        i = iIntValue2;
        leftPadding = template437.getLeftPadding();
        if (leftPadding != null) {
            iIntValue3 = leftPadding.intValue();
        } else {
            iIntValue3 = 0;
        }
        Integer rightPadding2 = template437.getRightPadding();
        return new SeparatorRM(theme, i, iIntValue, rightPadding2 != null ? rightPadding2.intValue() : 0, iIntValue3);
    }

    public static final RecyclerViewType toRM(Template438 template438) {
        Intrinsics.checkNotNullParameter(template438, "<this>");
        Media media = template438.getMedia();
        String mediaType = media != null ? media.getMediaType() : null;
        Media media2 = template438.getMedia();
        String mediaPath = media2 != null ? media2.getMediaPath() : null;
        Media media3 = template438.getMedia();
        String previewPath = media3 != null ? media3.getPreviewPath() : null;
        Media media4 = template438.getMedia();
        return new InlineMediaRM(mediaType, mediaPath, previewPath, media4 != null ? media4.getAccessibilityDescription() : null);
    }

    public static final RecyclerViewType toRM(Template440 template440) {
        Intrinsics.checkNotNullParameter(template440, "<this>");
        return new CountdownCardRM(template440.getCountdownValue(), template440.getCountdownTitleAccessibility(), template440.getTitle(), template440.getBody(), template440.getAccessibilityBody());
    }

    public static final RecyclerViewType toRM(Template441 template441) {
        Intrinsics.checkNotNullParameter(template441, "<this>");
        return new TitleBodyButtonRM(template441.getTitle(), template441.getAccessibilityTitle(), template441.getBody(), template441.getAccessibilityBody(), toModel(template441.getCta()));
    }

    public static final TitleBodyButtonMBleM toModel(Template441 template441) {
        Intrinsics.checkNotNullParameter(template441, "<this>");
        return new TitleBodyButtonMBleM(template441.getTitle(), template441.getAccessibilityTitle(), template441.getBody(), template441.getAccessibilityBody(), toModel(template441.getCta()));
    }

    public static final RecyclerViewType toRM(Template451 template451) {
        Intrinsics.checkNotNullParameter(template451, "<this>");
        return new RoundedCardWithCTARM(template451);
    }

    public static final RecyclerViewType toRM(Template455 template455) {
        Intrinsics.checkNotNullParameter(template455, "<this>");
        return new GroupedListRM(template455);
    }

    public static final RecyclerViewType toRM(Template456 template456) {
        Intrinsics.checkNotNullParameter(template456, "<this>");
        return new IconTextRM(template456);
    }

    public static final RecyclerViewType toRM(Template428 template428) {
        Intrinsics.checkNotNullParameter(template428, "<this>");
        String categoryLabel = template428.getCategoryLabel();
        String title = template428.getTitle();
        Media media = template428.getMedia();
        ActionEvent actionEventBuildActionEvent = buildActionEvent(template428.getAction());
        FeaturedContentCardRM.CardType.Companion companion = FeaturedContentCardRM.CardType.INSTANCE;
        String type = template428.getType();
        if (type == null) {
            type = "";
        }
        return new FeaturedContentCardRM(categoryLabel, title, media, actionEventBuildActionEvent, companion.getType(type));
    }

    public static final RoundedButtonRM toRM(Template203 template203) {
        Intrinsics.checkNotNullParameter(template203, "<this>");
        return new RoundedButtonRM(getRoundedButtonModel(template203));
    }

    public static final RoundedButtonModel getRoundedButtonModel(Template203 template203) {
        Intrinsics.checkNotNullParameter(template203, "<this>");
        return new RoundedButtonModel(template203.getLabel(), getRoundedButtonThemeFromString(template203.getTheme()), null, false, null, template203.getAccessibilityLabel(), null, null, buildActionEvent(template203.getAction()), null, null, 1756, null);
    }

    @SuppressLint({"ResourceAsColor"})
    public static final RoundedButtonModel toModel(Template203 template203) {
        Intrinsics.checkNotNullParameter(template203, "<this>");
        String label = template203.getLabel();
        RoundedButtonTheme roundedButtonThemeFromString = getRoundedButtonThemeFromString(template203.getTheme());
        String accessibilityLabel = template203.getAccessibilityLabel();
        ActionEvent actionEventBuildActionEvent = buildActionEvent(template203.getAction());
        int i = R.dimen.margin_normal;
        return new RoundedButtonModel(label, roundedButtonThemeFromString, null, false, null, accessibilityLabel, Integer.valueOf(i), Integer.valueOf(i), actionEventBuildActionEvent, Integer.valueOf(R.dimen.button_height), Integer.valueOf(R$id.roundedButton), 28, null);
    }

    public static final RecyclerViewType toRM(Template205 template205) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(template205, "<this>");
        List<Template203> buttons = template205.getButtons();
        if (buttons != null) {
            List<Template203> list = buttons;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(toModel((Template203) it.next()));
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new ButtonsLayoutViewRM(CollectionsKt.toList(listEmptyList));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:12:0x001e A[RETURN] */
    private static final RoundedButtonTheme getRoundedButtonThemeFromString(String str) {
        for (RoundedButtonTheme roundedButtonTheme : RoundedButtonTheme.values()) {
            if (Intrinsics.areEqual(roundedButtonTheme.getServiceValue(), str)) {
                if (roundedButtonTheme == null) {
                    return RoundedButtonTheme.PRIMARY;
                }
                return roundedButtonTheme;
            }
        }
        roundedButtonTheme = null;
        if (roundedButtonTheme == null) {
            return RoundedButtonTheme.PRIMARY;
        }
        return roundedButtonTheme;
    }

    public static final ActionEvent buildActionEvent(Template414 template414) {
        if (template414 == null) {
            return null;
        }
        ActionEvent.ActionType type = ActionEvent.ActionType.INSTANCE.getType(template414.getType());
        String value = template414.getValue();
        if (value == null) {
            value = "";
        }
        Template415 analytics = template414.getAnalytics();
        String type2 = analytics != null ? analytics.getType() : null;
        Template415 analytics2 = template414.getAnalytics();
        String value2 = analytics2 != null ? analytics2.getValue() : null;
        Template415 analytics3 = template414.getAnalytics();
        return new ActionEvent(type, value, type2, value2, analytics3 != null ? analytics3.getData() : null, null, 32, null);
    }

    public static final Template415 buildTemplate415(ActionEvent actionEvent) {
        Intrinsics.checkNotNullParameter(actionEvent, "actionEvent");
        return new Template415(actionEvent.getAnalyticsType(), actionEvent.getAnalyticsAction(), actionEvent.getAnalyticsParams());
    }

    public static final RecyclerViewType toRM(Template401 template401) {
        Intrinsics.checkNotNullParameter(template401, "<this>");
        return new MusterDrillTitleStatusDescriptionRM(template401.getTitle(), template401.getStatusText(), template401.getStatusIcon(), template401.getStatusIconColor(), template401.getDescription(), template401.getAccessibilityTitle(), template401.getAccessibilityStatus(), template401.getAccessibilityDescription());
    }

    public static final RecyclerViewType toRm(Template453 template453) {
        Intrinsics.checkNotNullParameter(template453, "<this>");
        return new SquaredCardWithCTAsRM(template453);
    }

    public static final RecyclerViewType toRM(Template454 template454) {
        Intrinsics.checkNotNullParameter(template454, "<this>");
        return new BiteSizeSquaredCardRM(template454);
    }

    public static final RecyclerViewType toRM(Template6 template6) {
        Intrinsics.checkNotNullParameter(template6, "<this>");
        String title = template6.getTitle();
        if (title == null) {
            title = "";
        }
        Boolean showTopDivider = template6.getShowTopDivider();
        return new CenteredTitleTextRM(title, showTopDivider != null ? showTopDivider.booleanValue() : false);
    }
}
