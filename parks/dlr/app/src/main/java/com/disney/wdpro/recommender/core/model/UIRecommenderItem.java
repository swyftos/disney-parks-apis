package com.disney.wdpro.recommender.core.model;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.cms.database.dto.model.MediaFileData;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.PositionData;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.ProgressData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.MetaTierConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.RecommenderIndicatorType;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.support.dashboard.Action;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\b¹\u0002º\u0002»\u0002¼\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0007\u0010¥\u0002\u001a\u00020%J\u0011\u0010¦\u0002\u001a\f\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0099\u0001J\u0011\u0010§\u0002\u001a\f\u0012\u0005\u0012\u00030Î\u0001\u0018\u00010\u0099\u0001J\u001b\u0010¨\u0002\u001a\u00030\u0087\u00022\u0011\u0010©\u0002\u001a\f\u0012\u0005\u0012\u00030Î\u0001\u0018\u00010\u0099\u0001J\u0013\u0010\u00ad\u0002\u001a\u00030³\u00012\u0007\u0010®\u0002\u001a\u00020\u0001H\u0016J\u0013\u0010¯\u0002\u001a\u00030³\u00012\u0007\u0010®\u0002\u001a\u00020\u0001H\u0016J\t\u0010°\u0002\u001a\u00020%H\u0016J\u0007\u0010±\u0002\u001a\u00020%J\t\u0010²\u0002\u001a\u0004\u0018\u00010\nJ\t\u0010³\u0002\u001a\u0004\u0018\u00010\nJ\u0007\u0010¸\u0002\u001a\u00020\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\fR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\fR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\"\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001f\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020*\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010-\u001a\u0004\u0018\u00010.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u00101\u001a\u0004\u0018\u000102¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u00105\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\fR\u0013\u00107\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\fR\u0013\u00109\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\fR\u0013\u0010;\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\fR\u0013\u0010=\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\fR\u0013\u0010?\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\fR\u0013\u0010A\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\fR\u0013\u0010C\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0019R\u001c\u0010E\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u0012R\u0013\u0010H\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\fR\u0013\u0010J\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\fR\u0013\u0010L\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\fR\u0013\u0010N\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\fR\u0011\u0010P\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010'R\u0013\u0010R\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\fR\u001c\u0010T\u001a\u0004\u0018\u00010UX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001c\u0010Z\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\f\"\u0004\b\\\u0010\u0012R\u0013\u0010]\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b^\u0010\u0019R\u001c\u0010_\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\f\"\u0004\ba\u0010\u0012R\u001c\u0010b\u001a\u0004\u0018\u00010cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u0010h\u001a\u0004\u0018\u00010iX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0013\u0010n\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\fR\u001c\u0010p\u001a\u0004\u0018\u00010iX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010k\"\u0004\br\u0010mR\u0013\u0010s\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bt\u0010\fR\u0013\u0010u\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bv\u0010\fR\"\u0010w\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010xX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R#\u0010~\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010xX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010{\"\u0005\b\u0080\u0001\u0010}R\"\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010\f\"\u0005\b\u0089\u0001\u0010\u0012R\u0015\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010\fR\u001f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\f\"\u0005\b\u008e\u0001\u0010\u0012R\"\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\f\"\u0005\b\u0097\u0001\u0010\u0012R\u0019\u0010\u0098\u0001\u001a\f\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0099\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010\f\"\u0005\b\u009d\u0001\u0010\u0012R\u001f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010\f\"\u0005\b \u0001\u0010\u0012R\u0015\u0010¡\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\b¢\u0001\u0010\fR\u0015\u0010£\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\b¤\u0001\u0010\fR\u0015\u0010¥\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\b¦\u0001\u0010\fR\u0015\u0010§\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\b¨\u0001\u0010\fR\u0015\u0010©\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\bª\u0001\u0010\fR\u0015\u0010«\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\b¬\u0001\u0010\fR\u0015\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\b®\u0001\u0010\fR\u001f\u0010¯\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0001\u0010\f\"\u0005\b±\u0001\u0010\u0012R \u0010²\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b²\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R \u0010·\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b·\u0001\u0010´\u0001\"\u0006\b¸\u0001\u0010¶\u0001R \u0010¹\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bº\u0001\u0010´\u0001\"\u0006\b»\u0001\u0010¶\u0001R\u001f\u0010¼\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b½\u0001\u0010\f\"\u0005\b¾\u0001\u0010\u0012R\u001e\u0010¿\u0001\u001a\u00020%X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bÀ\u0001\u0010'\"\u0006\bÁ\u0001\u0010Â\u0001R\u001f\u0010Ã\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÄ\u0001\u0010\f\"\u0005\bÅ\u0001\u0010\u0012R\u001e\u0010Æ\u0001\u001a\u00020%X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bÇ\u0001\u0010'\"\u0006\bÈ\u0001\u0010Â\u0001R\u0015\u0010É\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\bÊ\u0001\u0010\fR\u0015\u0010Ë\u0001\u001a\u0004\u0018\u00010\n¢\u0006\t\n\u0000\u001a\u0005\bÌ\u0001\u0010\fR\u0019\u0010Í\u0001\u001a\f\u0012\u0005\u0012\u00030Î\u0001\u0018\u00010\u0099\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R-\u0010Ï\u0001\u001a\u0011\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010Ð\u0001X\u0096\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bÑ\u0001\u0010,\"\u0006\bÒ\u0001\u0010Ó\u0001R \u0010Ô\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÕ\u0001\u0010´\u0001\"\u0006\bÖ\u0001\u0010¶\u0001R \u0010×\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bØ\u0001\u0010´\u0001\"\u0006\bÙ\u0001\u0010¶\u0001R \u0010Ú\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÛ\u0001\u0010´\u0001\"\u0006\bÜ\u0001\u0010¶\u0001R\u001e\u0010Ý\u0001\u001a\u00020%X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bÞ\u0001\u0010'\"\u0006\bß\u0001\u0010Â\u0001R \u0010à\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bá\u0001\u0010´\u0001\"\u0006\bâ\u0001\u0010¶\u0001R\u001f\u0010ã\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bä\u0001\u0010\f\"\u0005\bå\u0001\u0010\u0012R \u0010æ\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bæ\u0001\u0010´\u0001\"\u0006\bç\u0001\u0010¶\u0001R%\u0010è\u0001\u001a\u0005\u0018\u00010³\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010í\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R%\u0010î\u0001\u001a\u0005\u0018\u00010³\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010í\u0001\u001a\u0006\bï\u0001\u0010ê\u0001\"\u0006\bð\u0001\u0010ì\u0001R%\u0010ñ\u0001\u001a\u0005\u0018\u00010³\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010í\u0001\u001a\u0006\bò\u0001\u0010ê\u0001\"\u0006\bó\u0001\u0010ì\u0001R%\u0010ô\u0001\u001a\u0005\u0018\u00010³\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010í\u0001\u001a\u0006\bõ\u0001\u0010ê\u0001\"\u0006\bö\u0001\u0010ì\u0001R&\u0010÷\u0001\u001a\u000b\u0012\u0005\u0012\u00030ø\u0001\u0018\u00010xX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bù\u0001\u0010{\"\u0005\bú\u0001\u0010}R\u001e\u0010û\u0001\u001a\u00020%X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bü\u0001\u0010'\"\u0006\bý\u0001\u0010Â\u0001R\u0017\u0010þ\u0001\u001a\u0005\u0018\u00010ÿ\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R?\u0010\u0082\u0002\u001a\"\u0012\u0016\u0012\u00140\u0084\u0002¢\u0006\u000e\b\u0085\u0002\u0012\t\b\u0013\u0012\u0005\b\b(\u0086\u0002\u0012\u0005\u0012\u00030\u0087\u00020\u0083\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002R9\u0010\u008c\u0002\u001a\u001c\u0012\u0007\u0012\u0005\u0018\u00010\u008e\u0002\u0012\u0005\u0012\u00030\u008f\u0002\u0012\u0005\u0012\u00030\u0087\u0002\u0018\u00010\u008d\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0006\b\u0092\u0002\u0010\u0093\u0002R\"\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u008e\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R)\u0010\u0099\u0002\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0005\u0012\u00030\u009a\u0002\u0018\u00010)j\u0005\u0018\u0001`\u009b\u0002¢\u0006\t\n\u0000\u001a\u0005\b\u009c\u0002\u0010,R\u0017\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u009e\u0002¢\u0006\n\n\u0000\u001a\u0006\b\u009f\u0002\u0010 \u0002R\u0017\u0010¡\u0002\u001a\u0005\u0018\u00010¢\u0002¢\u0006\n\n\u0000\u001a\u0006\b£\u0002\u0010¤\u0002R\u0015\u0010ª\u0002\u001a\u00030³\u00018F¢\u0006\b\u001a\u0006\bª\u0002\u0010´\u0001R\u0013\u0010«\u0002\u001a\u00020\n8F¢\u0006\u0007\u001a\u0005\b¬\u0002\u0010\fR\u0015\u0010´\u0002\u001a\u0004\u0018\u00010\n8F¢\u0006\u0007\u001a\u0005\bµ\u0002\u0010\fR\u0015\u0010¶\u0002\u001a\u0004\u0018\u00010\n8F¢\u0006\u0007\u001a\u0005\b·\u0002\u0010\f¨\u0006½\u0002"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Ljava/io/Serializable;", "builder", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;", "<init>", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;)V", "getBuilder", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;", RecommenderConstants.ID, "", "getId", "()Ljava/lang/String;", "facilityId", "getFacilityId", "avatarURL", "getAvatarURL", "setAvatarURL", "(Ljava/lang/String;)V", RecommenderThemerConstants.NAME, "getName", "setName", "itemName", "Landroid/text/Spannable;", "getItemName", "()Landroid/text/Spannable;", "park", "getPark", "land", "getLand", "startDate", "Ljava/util/Date;", "getStartDate", "()Ljava/util/Date;", RecommenderConstants.END_DATE, "getEndDate", RecommenderThemerConstants.PARTY_SIZE, "", "getPartySize", "()I", "links", "", "Lcom/disney/wdpro/service/model/itinerary/Link;", "getLinks", "()Ljava/util/Map;", "itineraryItem", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "getItineraryItem", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "viewingArea", "getViewingArea", "cuisine", "getCuisine", "startTimeHeader", "getStartTimeHeader", "startTime", "getStartTime", "endTimeHeader", "getEndTimeHeader", "endTime", "getEndTime", "recommendedArrivalHeader", "getRecommendedArrivalHeader", "helperHeader", "getHelperHeader", "recommendedArrivalTime", "getRecommendedArrivalTime", "setRecommendedArrivalTime", "forecastedWaitTimeHeader", "getForecastedWaitTimeHeader", "forecastedWaitTime", "getForecastedWaitTime", "showtimeReservationTimeHeader", "getShowtimeReservationTimeHeader", "showtimeReservationTime", "getShowtimeReservationTime", "progressBarProgress", "getProgressBarProgress", "pricePerGuest", "getPricePerGuest", "statusTextIcon", "Landroid/text/Spanned;", "getStatusTextIcon", "()Landroid/text/Spanned;", "setStatusTextIcon", "(Landroid/text/Spanned;)V", "statusDescription", "getStatusDescription", "setStatusDescription", "itemDescription", "getItemDescription", "primaryCTALabel", "getPrimaryCTALabel", "setPrimaryCTALabel", "primaryCTAAction", "Lcom/disney/wdpro/support/dashboard/Action;", "getPrimaryCTAAction", "()Lcom/disney/wdpro/support/dashboard/Action;", "setPrimaryCTAAction", "(Lcom/disney/wdpro/support/dashboard/Action;)V", "primaryDeepLink", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "getPrimaryDeepLink", "()Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "setPrimaryDeepLink", "(Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;)V", "secondaryCTALabel", "getSecondaryCTALabel", "secondaryDeepLink", "getSecondaryDeepLink", "setSecondaryDeepLink", "activityType", "getActivityType", "activityTypeIcon", "getActivityTypeIcon", "statuses", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "getStatuses", "()Ljava/util/List;", "setStatuses", "(Ljava/util/List;)V", "footers", "getFooters", "setFooters", "bottomDescription", "Lcom/disney/wdpro/recommender/core/model/BottomDescription;", "getBottomDescription", "()Lcom/disney/wdpro/recommender/core/model/BottomDescription;", "setBottomDescription", "(Lcom/disney/wdpro/recommender/core/model/BottomDescription;)V", LottieLoaderFragment.ARG_LOADING_MESSAGE, "getLoadingMessage", "setLoadingMessage", "itemType", "getItemType", "recommendedActivityType", "getRecommendedActivityType", "setRecommendedActivityType", "recommenderRAActivityContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "getRecommenderRAActivityContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "setRecommenderRAActivityContent", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;)V", "recommendedActivityParkId", "getRecommendedActivityParkId", "setRecommendedActivityParkId", "_guestList", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "cardAccessibilityLabel", "getCardAccessibilityLabel", "setCardAccessibilityLabel", "cardAccessibilityHint", "getCardAccessibilityHint", "setCardAccessibilityHint", "activityTypeAccessibilityLabel", "getActivityTypeAccessibilityLabel", "planDetailsAccessibilityLabel", "getPlanDetailsAccessibilityLabel", "guestAvatarAccessibilityLabel", "getGuestAvatarAccessibilityLabel", "guestAvatarAccessibilityHint", "getGuestAvatarAccessibilityHint", "disclaimerPolicyAccessibilityLabel", "getDisclaimerPolicyAccessibilityLabel", "ellipsesMenuButtonAccessibilityLabel", "getEllipsesMenuButtonAccessibilityLabel", "statusImageURL", "getStatusImageURL", "analyticsTag", "getAnalyticsTag", "setAnalyticsTag", "isExistingPlanItem", "", "()Z", "setExistingPlanItem", "(Z)V", "isRecommendedActivityItem", "setRecommendedActivityItem", "showRecommendationBackground", "getShowRecommendationBackground", "setShowRecommendationBackground", "virtualQueueProgressContentId", "getVirtualQueueProgressContentId", "setVirtualQueueProgressContentId", "virtualQueueProgressState", "getVirtualQueueProgressState", "setVirtualQueueProgressState", "(I)V", "detailsDeepLinkURL", "getDetailsDeepLinkURL", "setDetailsDeepLinkURL", "priorityLevel", "getPriorityLevel", "setPriorityLevel", "dashboardImageType", "getDashboardImageType", "dashboardImageUrl", "getDashboardImageUrl", "_submenuTypes", "Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "analyticsContext", "", "getAnalyticsContext", "setAnalyticsContext", "(Ljava/util/Map;)V", "hideImage", "getHideImage", "setHideImage", "heightConsiderationsSelected", "getHeightConsiderationsSelected", "setHeightConsiderationsSelected", "showAccessibilitySelected", "getShowAccessibilitySelected", "setShowAccessibilitySelected", "_metaTier", "get_metaTier", "set_metaTier", "hasWhyThis", "getHasWhyThis", "setHasWhyThis", "whyThisDescription", "getWhyThisDescription", "setWhyThisDescription", "isMustDo", "setMustDo", "hideParkPass", "getHideParkPass", "()Ljava/lang/Boolean;", "setHideParkPass", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "hideLocationHeader", "getHideLocationHeader", "setHideLocationHeader", "hideParkName", "getHideParkName", "setHideParkName", "disableItemClick", "getDisableItemClick", "setDisableItemClick", "sListItems", "Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "getSListItems", "setSListItems", "_viewType", "get_viewType", "set_viewType", "thumbnail", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getThumbnail", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "rAAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lkotlin/ParameterName;", "destination", "", "getRAAction", "()Lkotlin/jvm/functions/Function1;", "setRAAction", "(Lkotlin/jvm/functions/Function1;)V", "analyticsTracker", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "getAnalyticsTracker", "()Lkotlin/jvm/functions/Function2;", "setAnalyticsTracker", "(Lkotlin/jvm/functions/Function2;)V", "cardTrackingContent", "getCardTrackingContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "setCardTrackingContent", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;)V", "imageData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getImageData", "bundleBannerContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "getBundleBannerContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "premierBannerUIContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "getPremierBannerUIContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "metaTier", "getGuestList", "getSubmenuTypes", "updateSubmenuTypes", "updatedSubmenus", "isCancelLinkAvailable", "trimmedName", "getTrimmedName", "compareContentTo", "other", "isTheSameAs", "getViewType", "getCommitmentLevel", "getHeroAnimationUrl", "getSquareAnimationUrl", "facilityName", "getFacilityName", "entityType", "getEntityType", "generateBuilder", "Builder", "StatusInfo", "UserAlertAnalyticsType", "AnalyticsType", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UIRecommenderItem implements MADiffUtilAdapterItem, Serializable {
    public static final int $stable = 8;

    @Nullable
    private final List<Guest> _guestList;
    private int _metaTier;

    @Nullable
    private List<? extends SubMenuType> _submenuTypes;
    private int _viewType;

    @Nullable
    private final String activityType;

    @Nullable
    private final String activityTypeAccessibilityLabel;

    @Nullable
    private final String activityTypeIcon;

    @Nullable
    private Map<String, String> analyticsContext;

    @Nullable
    private String analyticsTag;

    @Nullable
    private Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTracker;

    @Nullable
    private String avatarURL;

    @Nullable
    private BottomDescription bottomDescription;

    @NotNull
    private final Builder builder;

    @Nullable
    private final RecommenderLLBundleContent bundleBannerContent;

    @Nullable
    private String cardAccessibilityHint;

    @Nullable
    private String cardAccessibilityLabel;

    @Nullable
    private RecommenderTrackingContent cardTrackingContent;

    @Nullable
    private final String cuisine;

    @Nullable
    private final String dashboardImageType;

    @Nullable
    private final String dashboardImageUrl;

    @Nullable
    private String detailsDeepLinkURL;

    @Nullable
    private Boolean disableItemClick;

    @Nullable
    private final String disclaimerPolicyAccessibilityLabel;

    @Nullable
    private final String ellipsesMenuButtonAccessibilityLabel;

    @Nullable
    private final Date endDate;

    @Nullable
    private final String endTime;

    @Nullable
    private final String endTimeHeader;

    @Nullable
    private final Facility facility;

    @Nullable
    private final String facilityId;

    @Nullable
    private List<StatusInfo> footers;

    @Nullable
    private final String forecastedWaitTime;

    @Nullable
    private final String forecastedWaitTimeHeader;

    @Nullable
    private final String guestAvatarAccessibilityHint;

    @Nullable
    private final String guestAvatarAccessibilityLabel;
    private boolean hasWhyThis;
    private boolean heightConsiderationsSelected;

    @Nullable
    private final Spannable helperHeader;
    private boolean hideImage;

    @Nullable
    private Boolean hideLocationHeader;

    @Nullable
    private Boolean hideParkName;

    @Nullable
    private Boolean hideParkPass;

    @NotNull
    private final String id;

    @Nullable
    private final Map<String, MediaFileData> imageData;
    private boolean isExistingPlanItem;
    private boolean isMustDo;
    private boolean isRecommendedActivityItem;

    @Nullable
    private final Spannable itemDescription;

    @Nullable
    private final Spannable itemName;

    @Nullable
    private final String itemType;

    @Nullable
    private final transient ItineraryItem itineraryItem;

    @Nullable
    private final String land;

    @Nullable
    private final Map<String, Link> links;

    @Nullable
    private String loadingMessage;

    @NotNull
    private String name;

    @Nullable
    private final String park;
    private final int partySize;

    @Nullable
    private final String planDetailsAccessibilityLabel;

    @Nullable
    private final RecommenderPremierPassBannerContent premierBannerUIContent;

    @Nullable
    private final String pricePerGuest;

    @Nullable
    private Action primaryCTAAction;

    @Nullable
    private String primaryCTALabel;

    @Nullable
    private transient DeepLinkNavigationEntry primaryDeepLink;
    private int priorityLevel;
    private final int progressBarProgress;

    @NotNull
    private Function1<? super Action.DeepLink, Unit> rAAction;

    @Nullable
    private String recommendedActivityParkId;

    @Nullable
    private String recommendedActivityType;

    @Nullable
    private final String recommendedArrivalHeader;

    @Nullable
    private String recommendedArrivalTime;

    @Nullable
    private RecommenderRAContent recommenderRAActivityContent;

    @Nullable
    private List<SList1.Builder> sListItems;

    @Nullable
    private final String secondaryCTALabel;

    @Nullable
    private transient DeepLinkNavigationEntry secondaryDeepLink;
    private boolean showAccessibilitySelected;
    private boolean showRecommendationBackground;

    @Nullable
    private final String showtimeReservationTime;

    @Nullable
    private final String showtimeReservationTimeHeader;

    @Nullable
    private final Date startDate;

    @Nullable
    private final String startTime;

    @Nullable
    private final String startTimeHeader;

    @Nullable
    private String statusDescription;

    @Nullable
    private final String statusImageURL;

    @Nullable
    private Spanned statusTextIcon;

    @Nullable
    private List<StatusInfo> statuses;

    @Nullable
    private final MAAssetType thumbnail;

    @Nullable
    private final String viewingArea;

    @Nullable
    private String virtualQueueProgressContentId;
    private int virtualQueueProgressState;

    @Nullable
    private String whyThisDescription;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$AnalyticsType;", "", RecommenderThemerConstants.TYPE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "OPEN_PEEK", "KEEP_ITINERARY", "REMOVE_ITEM", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AnalyticsType {
        OPEN_PEEK("openPeek"),
        KEEP_ITINERARY("keepItinerary"),
        REMOVE_ITEM("removeItem");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String type;

        AnalyticsType(String str) {
            this.type = str;
        }

        @NotNull
        public static EnumEntries<AnalyticsType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    @Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0007\u0010Ó\u0002\u001a\u00020\u0000J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0017J\u0010\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0017J\u0010\u0010(\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0017J\u0010\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010,J\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010,J\u000e\u00104\u001a\u00020\u00002\u0006\u00104\u001a\u000205J\u001c\u0010:\u001a\u00020\u00002\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020<\u0018\u00010;J\u0010\u0010A\u001a\u00020\u00002\b\u0010A\u001a\u0004\u0018\u00010BJ\u0010\u0010G\u001a\u00020\u00002\b\u0010G\u001a\u0004\u0018\u00010HJ\u0011\u0010Ú\u0001\u001a\u00020\u00002\b\u0010Ú\u0001\u001a\u00030Û\u0001J\u0011\u0010ß\u0001\u001a\u00020\u00002\b\u0010ß\u0001\u001a\u00030Û\u0001J\u0012\u0010±\u0001\u001a\u00020\u00002\t\u0010±\u0001\u001a\u0004\u0018\u00010\u0017J\u0011\u0010´\u0001\u001a\u00020\u00002\b\u0010´\u0001\u001a\u00030µ\u0001J\u0012\u0010º\u0001\u001a\u00020\u00002\t\u0010Ô\u0002\u001a\u0004\u0018\u00010\u0017J\u0011\u0010á\u0001\u001a\u00020\u00002\b\u0010á\u0001\u001a\u00030Û\u0001J\u0010\u0010M\u001a\u00020\u00002\b\u0010M\u001a\u0004\u0018\u00010\u0017J\u0010\u0010P\u001a\u00020\u00002\b\u0010P\u001a\u0004\u0018\u00010\u0017J\u0010\u0010S\u001a\u00020\u00002\b\u0010S\u001a\u0004\u0018\u00010\u0017J\u0010\u0010V\u001a\u00020\u00002\b\u0010V\u001a\u0004\u0018\u00010\u0017J\u0010\u0010Y\u001a\u00020\u00002\b\u0010Y\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\\\u001a\u00020\u00002\b\u0010\\\u001a\u0004\u0018\u00010\u0017J\u0010\u0010_\u001a\u00020\u00002\b\u0010_\u001a\u0004\u0018\u00010\u0017J\u0010\u0010b\u001a\u00020\u00002\b\u0010b\u001a\u0004\u0018\u00010\u0017J\u0011\u0010Õ\u0002\u001a\u00020\u00002\b\u0010e\u001a\u0004\u0018\u00010\u0017J\u0011\u0010Ö\u0002\u001a\u00020\u00002\b\u0010h\u001a\u0004\u0018\u00010\u0017J\u0010\u0010k\u001a\u00020\u00002\b\u0010k\u001a\u0004\u0018\u00010\u0017J\u0010\u0010n\u001a\u00020\u00002\b\u0010n\u001a\u0004\u0018\u00010\u0017J\u000f\u0010q\u001a\u00020\u00002\u0007\u0010×\u0002\u001a\u000205J\u0010\u0010}\u001a\u00020\u00002\b\u0010}\u001a\u0004\u0018\u00010\u0017J \u0010Ø\u0002\u001a\u00020\u00002\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00172\f\b\u0002\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u0001J\u001c\u0010Ø\u0002\u001a\u00020\u00002\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001J \u0010Ù\u0002\u001a\u00020\u00002\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00172\f\b\u0002\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008a\u0001J\u0012\u0010\u0095\u0001\u001a\u00020\u00002\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010\u0098\u0001\u001a\u00020\u00002\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0017J\u0011\u0010Ú\u0002\u001a\u00020\u00002\b\u0010Ú\u0002\u001a\u00030\u009d\u0001J\u001a\u0010\u009b\u0001\u001a\u00020\u00002\u0011\u0010\u009b\u0001\u001a\f\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010\u009c\u0001J\u0011\u0010Û\u0002\u001a\u00020\u00002\b\u0010Ü\u0002\u001a\u00030\u009d\u0001J\u001a\u0010Û\u0002\u001a\u00020\u00002\b\u0010Ü\u0002\u001a\u00030\u009d\u00012\u0007\u0010Ý\u0002\u001a\u000205J\u001a\u0010¢\u0001\u001a\u00020\u00002\u0011\u0010¢\u0001\u001a\f\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010\u009c\u0001J\u0013\u0010¥\u0001\u001a\u00020\u00002\n\u0010¥\u0001\u001a\u0005\u0018\u00010¦\u0001J\u001a\u0010½\u0001\u001a\u00020\u00002\u0011\u0010½\u0001\u001a\f\u0012\u0005\u0012\u00030¿\u0001\u0018\u00010¾\u0001J\u0012\u0010®\u0001\u001a\u00020\u00002\t\u0010®\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010«\u0001\u001a\u00020\u00002\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0017J\u001a\u0010ü\u0001\u001a\u00020\u00002\u0011\u0010ü\u0001\u001a\f\u0012\u0005\u0012\u00030ý\u0001\u0018\u00010¾\u0001J\u0012\u0010Â\u0001\u001a\u00020\u00002\t\u0010Â\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010Å\u0001\u001a\u00020\u00002\t\u0010Å\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010È\u0001\u001a\u00020\u00002\t\u0010È\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010Ë\u0001\u001a\u00020\u00002\t\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010Î\u0001\u001a\u00020\u00002\t\u0010Î\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010Ñ\u0001\u001a\u00020\u00002\t\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010Ô\u0001\u001a\u00020\u00002\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010×\u0001\u001a\u00020\u00002\t\u0010×\u0001\u001a\u0004\u0018\u00010\u0017J\u001d\u0010Þ\u0002\u001a\u00020\u00002\t\u0010ß\u0002\u001a\u0004\u0018\u00010\u00172\t\b\u0002\u0010à\u0002\u001a\u000205J\u0011\u0010t\u001a\u00020\u00002\t\u0010á\u0002\u001a\u0004\u0018\u00010\u0017J\u0012\u0010ä\u0001\u001a\u00020\u00002\t\u0010ä\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010í\u0001\u001a\u00020\u00002\t\u0010í\u0001\u001a\u0004\u0018\u00010\u0017J\u0010\u0010ð\u0001\u001a\u00020\u00002\u0007\u0010ð\u0001\u001a\u000205J\u0010\u0010ó\u0001\u001a\u00020\u00002\u0007\u0010â\u0002\u001a\u000205J\u0012\u0010ö\u0001\u001a\u00020\u00002\t\u0010ö\u0001\u001a\u0004\u0018\u00010\u0017J\u0012\u0010ù\u0001\u001a\u00020\u00002\t\u0010ù\u0001\u001a\u0004\u0018\u00010\u0017J\u001f\u0010\u0080\u0002\u001a\u00020\u00002\u0016\u0010\u0080\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0081\u0002J\u0011\u0010\u0084\u0002\u001a\u00020\u00002\b\u0010\u0084\u0002\u001a\u00030Û\u0001J\u0011\u0010\u0087\u0002\u001a\u00020\u00002\b\u0010\u0087\u0002\u001a\u00030Û\u0001J\u0011\u0010\u008a\u0002\u001a\u00020\u00002\b\u0010\u008a\u0002\u001a\u00030Û\u0001J\u0011\u0010\u008d\u0002\u001a\u00020\u00002\b\u0010\u008d\u0002\u001a\u00030Û\u0001J\u0012\u0010\u0090\u0002\u001a\u00020\u00002\t\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u0017J\u0011\u0010\u0099\u0002\u001a\u00020\u00002\b\u0010\u0099\u0002\u001a\u00030Û\u0001J\u0011\u0010\u009b\u0002\u001a\u00020\u00002\b\u0010\u009b\u0002\u001a\u00030Û\u0001J\u0011\u0010¡\u0002\u001a\u00020\u00002\b\u0010¡\u0002\u001a\u00030Û\u0001J\u001a\u0010¤\u0002\u001a\u00020\u00002\u0011\u0010¤\u0002\u001a\f\u0012\u0005\u0012\u00030¥\u0002\u0018\u00010\u009c\u0001J2\u0010³\u0002\u001a\u00020\u00002)\u0010«\u0002\u001a$\u0012\u0016\u0012\u00140\u00ad\u0002¢\u0006\u000e\b®\u0002\u0012\t\b\"\u0012\u0005\b\b(¯\u0002\u0012\u0005\u0012\u00030°\u0002\u0018\u00010¬\u0002J\"\u0010Â\u0002\u001a\u00020\u00002\u0019\u0010ã\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030Ã\u00020;j\u0003`Ä\u0002J\u0011\u0010Ç\u0002\u001a\u00020\u00002\b\u0010Ç\u0002\u001a\u00030È\u0002J\u0011\u0010Í\u0002\u001a\u00020\u00002\b\u0010Í\u0002\u001a\u00030Î\u0002JL\u0010»\u0002\u001a\u00020\u00002C\u0010µ\u0002\u001a>\u0012\u0018\u0012\u0016\u0018\u00010·\u0002¢\u0006\u000e\b®\u0002\u0012\t\b\"\u0012\u0005\b\b(ä\u0002\u0012\u0016\u0012\u00140¸\u0002¢\u0006\u000e\b®\u0002\u0012\t\b\"\u0012\u0005\b\b(å\u0002\u0012\u0005\u0012\u00030°\u0002\u0018\u00010¶\u0002J\u0013\u0010À\u0002\u001a\u00020\u00002\n\u0010ä\u0002\u001a\u0005\u0018\u00010·\u0002J\u0010\u0010æ\u0002\u001a\u00020\u00002\u0007\u0010æ\u0002\u001a\u000205J\u000f\u0010ç\u0002\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u000f\u0010è\u0002\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010é\u0002\u001a\u00020\u00002\u0007\u0010ê\u0002\u001a\u00020\u0005J\u0011\u0010ë\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\b\u0010ì\u0002\u001a\u00030í\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\"\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\u001c\u0010%\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001c\u0010(\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u001a\u00104\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020<\u0018\u00010;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010G\u001a\u0004\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001c\u0010M\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0019\"\u0004\bO\u0010\u001bR\u001c\u0010P\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0019\"\u0004\bR\u0010\u001bR\u001c\u0010S\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0019\"\u0004\bU\u0010\u001bR\u001c\u0010V\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0019\"\u0004\bX\u0010\u001bR\u001c\u0010Y\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0019\"\u0004\b[\u0010\u001bR\u001c\u0010\\\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0019\"\u0004\b^\u0010\u001bR\u001c\u0010_\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0019\"\u0004\ba\u0010\u001bR\u001c\u0010b\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0019\"\u0004\bd\u0010\u001bR\u001c\u0010e\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0019\"\u0004\bg\u0010\u001bR\u001c\u0010h\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0019\"\u0004\bj\u0010\u001bR\u001c\u0010k\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0019\"\u0004\bm\u0010\u001bR\u001c\u0010n\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0019\"\u0004\bp\u0010\u001bR\u001a\u0010q\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u00107\"\u0004\bs\u00109R\u001c\u0010t\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u0019\"\u0004\bv\u0010\u001bR\u001c\u0010w\u001a\u0004\u0018\u00010xX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001c\u0010}\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\u0019\"\u0004\b\u007f\u0010\u001bR\u001f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0019\"\u0005\b\u0082\u0001\u0010\u001bR\"\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\"\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0019\"\u0005\b\u0091\u0001\u0010\u001bR\"\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008a\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u008c\u0001\"\u0006\b\u0094\u0001\u0010\u008e\u0001R\u001f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0019\"\u0005\b\u0097\u0001\u0010\u001bR\u001f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0019\"\u0005\b\u009a\u0001\u0010\u001bR)\u0010\u009b\u0001\u001a\f\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010\u009c\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R)\u0010¢\u0001\u001a\f\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010\u009c\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b£\u0001\u0010\u009f\u0001\"\u0006\b¤\u0001\u0010¡\u0001R\"\u0010¥\u0001\u001a\u0005\u0018\u00010¦\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R\u001f\u0010«\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¬\u0001\u0010\u0019\"\u0005\b\u00ad\u0001\u0010\u001bR\u001f\u0010®\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¯\u0001\u0010\u0019\"\u0005\b°\u0001\u0010\u001bR\u001f\u0010±\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b²\u0001\u0010\u0019\"\u0005\b³\u0001\u0010\u001bR\"\u0010´\u0001\u001a\u0005\u0018\u00010µ\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R\u001f\u0010º\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b»\u0001\u0010\u0019\"\u0005\b¼\u0001\u0010\u001bR)\u0010½\u0001\u001a\f\u0012\u0005\u0012\u00030¿\u0001\u0018\u00010¾\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÀ\u0001\u0010\u009f\u0001\"\u0006\bÁ\u0001\u0010¡\u0001R\u001f\u0010Â\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÃ\u0001\u0010\u0019\"\u0005\bÄ\u0001\u0010\u001bR\u001f\u0010Å\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÆ\u0001\u0010\u0019\"\u0005\bÇ\u0001\u0010\u001bR\u001f\u0010È\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÉ\u0001\u0010\u0019\"\u0005\bÊ\u0001\u0010\u001bR\u001f\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÌ\u0001\u0010\u0019\"\u0005\bÍ\u0001\u0010\u001bR\u001f\u0010Î\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÏ\u0001\u0010\u0019\"\u0005\bÐ\u0001\u0010\u001bR\u001f\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÒ\u0001\u0010\u0019\"\u0005\bÓ\u0001\u0010\u001bR\u001f\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÕ\u0001\u0010\u0019\"\u0005\bÖ\u0001\u0010\u001bR\u001f\u0010×\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bØ\u0001\u0010\u0019\"\u0005\bÙ\u0001\u0010\u001bR \u0010Ú\u0001\u001a\u00030Û\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÚ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R \u0010ß\u0001\u001a\u00030Û\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bß\u0001\u0010Ü\u0001\"\u0006\bà\u0001\u0010Þ\u0001R \u0010á\u0001\u001a\u00030Û\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bâ\u0001\u0010Ü\u0001\"\u0006\bã\u0001\u0010Þ\u0001R\u001f\u0010ä\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bå\u0001\u0010\u0019\"\u0005\bæ\u0001\u0010\u001bR\u001f\u0010ç\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bè\u0001\u0010\u0019\"\u0005\bé\u0001\u0010\u001bR\u001d\u0010ê\u0001\u001a\u000205X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bë\u0001\u00107\"\u0005\bì\u0001\u00109R\u001f\u0010í\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bî\u0001\u0010\u0019\"\u0005\bï\u0001\u0010\u001bR\u001d\u0010ð\u0001\u001a\u000205X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bñ\u0001\u00107\"\u0005\bò\u0001\u00109R\u001d\u0010ó\u0001\u001a\u000205X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bô\u0001\u00107\"\u0005\bõ\u0001\u00109R\u001f\u0010ö\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b÷\u0001\u0010\u0019\"\u0005\bø\u0001\u0010\u001bR\u001f\u0010ù\u0001\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bú\u0001\u0010\u0019\"\u0005\bû\u0001\u0010\u001bR)\u0010ü\u0001\u001a\f\u0012\u0005\u0012\u00030ý\u0001\u0018\u00010¾\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bþ\u0001\u0010\u009f\u0001\"\u0006\bÿ\u0001\u0010¡\u0001R,\u0010\u0080\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0081\u0002X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0002\u0010>\"\u0005\b\u0083\u0002\u0010@R \u0010\u0084\u0002\u001a\u00030Û\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0002\u0010Ü\u0001\"\u0006\b\u0086\u0002\u0010Þ\u0001R \u0010\u0087\u0002\u001a\u00030Û\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0088\u0002\u0010Ü\u0001\"\u0006\b\u0089\u0002\u0010Þ\u0001R \u0010\u008a\u0002\u001a\u00030Û\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008b\u0002\u0010Ü\u0001\"\u0006\b\u008c\u0002\u0010Þ\u0001R \u0010\u008d\u0002\u001a\u00030Û\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0002\u0010Ü\u0001\"\u0006\b\u008f\u0002\u0010Þ\u0001R\u001f\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0002\u0010\u0019\"\u0005\b\u0092\u0002\u0010\u001bR\"\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u0094\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R \u0010\u0099\u0002\u001a\u00030Û\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0099\u0002\u0010Ü\u0001\"\u0006\b\u009a\u0002\u0010Þ\u0001R%\u0010\u009b\u0002\u001a\u0005\u0018\u00010Û\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010 \u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R%\u0010¡\u0002\u001a\u0005\u0018\u00010Û\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010 \u0002\u001a\u0006\b¢\u0002\u0010\u009d\u0002\"\u0006\b£\u0002\u0010\u009f\u0002R)\u0010¤\u0002\u001a\f\u0012\u0005\u0012\u00030¥\u0002\u0018\u00010\u009c\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¦\u0002\u0010\u009f\u0001\"\u0006\b§\u0002\u0010¡\u0001R\u001d\u0010¨\u0002\u001a\u000205X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b©\u0002\u00107\"\u0005\bª\u0002\u00109R?\u0010«\u0002\u001a\"\u0012\u0016\u0012\u00140\u00ad\u0002¢\u0006\u000e\b®\u0002\u0012\t\b\"\u0012\u0005\b\b(¯\u0002\u0012\u0005\u0012\u00030°\u00020¬\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b±\u0002\u0010²\u0002\"\u0006\b³\u0002\u0010´\u0002R9\u0010µ\u0002\u001a\u001c\u0012\u0007\u0012\u0005\u0018\u00010·\u0002\u0012\u0005\u0012\u00030¸\u0002\u0012\u0005\u0012\u00030°\u0002\u0018\u00010¶\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¹\u0002\u0010º\u0002\"\u0006\b»\u0002\u0010¼\u0002R\"\u0010½\u0002\u001a\u0005\u0018\u00010·\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¾\u0002\u0010¿\u0002\"\u0006\bÀ\u0002\u0010Á\u0002R3\u0010Â\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030Ã\u0002\u0018\u00010;j\u0005\u0018\u0001`Ä\u0002X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÅ\u0002\u0010>\"\u0005\bÆ\u0002\u0010@R\"\u0010Ç\u0002\u001a\u0005\u0018\u00010È\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÉ\u0002\u0010Ê\u0002\"\u0006\bË\u0002\u0010Ì\u0002R\"\u0010Í\u0002\u001a\u0005\u0018\u00010Î\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÏ\u0002\u0010Ð\u0002\"\u0006\bÑ\u0002\u0010Ò\u0002¨\u0006î\u0002"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;", "Ljava/io/Serializable;", "<init>", "()V", "itemDescription", "Landroid/text/Spannable;", "getItemDescription", "()Landroid/text/Spannable;", "setItemDescription", "(Landroid/text/Spannable;)V", "helperHeader", "getHelperHeader", "setHelperHeader", "itemName", "getItemName", "setItemName", "thumbnail", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getThumbnail", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "setThumbnail", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", RecommenderConstants.ID, "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "facilityId", "getFacilityId", "setFacilityId", "avatarURL", "getAvatarURL", "setAvatarURL", RecommenderThemerConstants.NAME, "getName", "setName", "park", "getPark", "setPark", "land", "getLand", "setLand", "startDate", "Ljava/util/Date;", "getStartDate", "()Ljava/util/Date;", "setStartDate", "(Ljava/util/Date;)V", RecommenderConstants.END_DATE, "getEndDate", "setEndDate", RecommenderThemerConstants.PARTY_SIZE, "", "getPartySize", "()I", "setPartySize", "(I)V", "links", "", "Lcom/disney/wdpro/service/model/itinerary/Link;", "getLinks", "()Ljava/util/Map;", "setLinks", "(Ljava/util/Map;)V", "itineraryItem", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "getItineraryItem", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "setItineraryItem", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)V", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "setFacility", "(Lcom/disney/wdpro/facility/model/Facility;)V", "viewingArea", "getViewingArea", "setViewingArea", "cuisine", "getCuisine", "setCuisine", "startTimeHeader", "getStartTimeHeader", "setStartTimeHeader", "startTime", "getStartTime", "setStartTime", "endTimeHeader", "getEndTimeHeader", "setEndTimeHeader", "endTime", "getEndTime", "setEndTime", "recommendedArrivalHeader", "getRecommendedArrivalHeader", "setRecommendedArrivalHeader", "recommendedArrivalTime", "getRecommendedArrivalTime", "setRecommendedArrivalTime", "forecastedWaitTimeHeader", "getForecastedWaitTimeHeader", "setForecastedWaitTimeHeader", "forecastedWaitTime", "getForecastedWaitTime", "setForecastedWaitTime", "showtimeReservationTimeHeader", "getShowtimeReservationTimeHeader", "setShowtimeReservationTimeHeader", "showtimeReservationTime", "getShowtimeReservationTime", "setShowtimeReservationTime", "progressBarProgress", "getProgressBarProgress", "setProgressBarProgress", "pricePerGuest", "getPricePerGuest", "setPricePerGuest", "statusTextIcon", "Landroid/text/Spanned;", "getStatusTextIcon", "()Landroid/text/Spanned;", "setStatusTextIcon", "(Landroid/text/Spanned;)V", "statusDescription", "getStatusDescription", "setStatusDescription", "primaryCTALabel", "getPrimaryCTALabel", "setPrimaryCTALabel", "primaryCTAAction", "Lcom/disney/wdpro/support/dashboard/Action;", "getPrimaryCTAAction", "()Lcom/disney/wdpro/support/dashboard/Action;", "setPrimaryCTAAction", "(Lcom/disney/wdpro/support/dashboard/Action;)V", "primaryDeepLink", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "getPrimaryDeepLink", "()Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "setPrimaryDeepLink", "(Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;)V", "secondaryCTALabel", "getSecondaryCTALabel", "setSecondaryCTALabel", "secondaryDeepLink", "getSecondaryDeepLink", "setSecondaryDeepLink", "activityType", "getActivityType", "setActivityType", "activityTypeIcon", "getActivityTypeIcon", "setActivityTypeIcon", "statuses", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "getStatuses", "()Ljava/util/List;", "setStatuses", "(Ljava/util/List;)V", "footers", "getFooters", "setFooters", "bottomDescription", "Lcom/disney/wdpro/recommender/core/model/BottomDescription;", "getBottomDescription", "()Lcom/disney/wdpro/recommender/core/model/BottomDescription;", "setBottomDescription", "(Lcom/disney/wdpro/recommender/core/model/BottomDescription;)V", LottieLoaderFragment.ARG_LOADING_MESSAGE, "getLoadingMessage", "setLoadingMessage", "itemType", "getItemType", "setItemType", "recommendedActivityType", "getRecommendedActivityType", "setRecommendedActivityType", "recommenderRAActivityContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "getRecommenderRAActivityContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "setRecommenderRAActivityContent", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;)V", "recommendedActivityParkId", "getRecommendedActivityParkId", "setRecommendedActivityParkId", "guestList", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "getGuestList", "setGuestList", "cardAccessibilityLabel", "getCardAccessibilityLabel", "setCardAccessibilityLabel", "cardAccessibilityHint", "getCardAccessibilityHint", "setCardAccessibilityHint", "activityTypeAccessibilityLabel", "getActivityTypeAccessibilityLabel", "setActivityTypeAccessibilityLabel", "planDetailsAccessibilityLabel", "getPlanDetailsAccessibilityLabel", "setPlanDetailsAccessibilityLabel", "guestAvatarAccessibilityLabel", "getGuestAvatarAccessibilityLabel", "setGuestAvatarAccessibilityLabel", "guestAvatarAccessibilityHint", "getGuestAvatarAccessibilityHint", "setGuestAvatarAccessibilityHint", "disclaimerPolicyAccessibilityLabel", "getDisclaimerPolicyAccessibilityLabel", "setDisclaimerPolicyAccessibilityLabel", "ellipsesMenuButtonAccessibilityLabel", "getEllipsesMenuButtonAccessibilityLabel", "setEllipsesMenuButtonAccessibilityLabel", "isExistingPlanItem", "", "()Z", "setExistingPlanItem", "(Z)V", "isRecommendedActivityItem", "setRecommendedActivityItem", "showRecommendationBackground", "getShowRecommendationBackground", "setShowRecommendationBackground", "statusImageURL", "getStatusImageURL", "setStatusImageURL", "virtualQueueProgressContentId", "getVirtualQueueProgressContentId", "setVirtualQueueProgressContentId", "virtualQueueProgressState", "getVirtualQueueProgressState", "setVirtualQueueProgressState", "detailsDeepLinkURL", "getDetailsDeepLinkURL", "setDetailsDeepLinkURL", "priorityLevel", "getPriorityLevel", "setPriorityLevel", "metaTierLevel", "getMetaTierLevel", "setMetaTierLevel", "dashboardImageType", "getDashboardImageType", "setDashboardImageType", "dashboardImageUrl", "getDashboardImageUrl", "setDashboardImageUrl", "submenuTypes", "Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "getSubmenuTypes", "setSubmenuTypes", "analyticsContext", "", "getAnalyticsContext", "setAnalyticsContext", "hideImage", "getHideImage", "setHideImage", "heightConsiderationsSelected", "getHeightConsiderationsSelected", "setHeightConsiderationsSelected", "showAccessibilitySelected", "getShowAccessibilitySelected", "setShowAccessibilitySelected", "hasWhyThis", "getHasWhyThis", "setHasWhyThis", "whyThisDescription", "getWhyThisDescription", "setWhyThisDescription", "recommenderIndicatorType", "Lcom/disney/wdpro/recommender/core/utils/RecommenderIndicatorType;", "getRecommenderIndicatorType", "()Lcom/disney/wdpro/recommender/core/utils/RecommenderIndicatorType;", "setRecommenderIndicatorType", "(Lcom/disney/wdpro/recommender/core/utils/RecommenderIndicatorType;)V", "isMustDo", "setMustDo", "hideParkPass", "getHideParkPass", "()Ljava/lang/Boolean;", "setHideParkPass", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "hideLocationHeader", "getHideLocationHeader", "setHideLocationHeader", "sListItems", "Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "getSListItems", "setSListItems", "viewTypeInt", "getViewTypeInt", "setViewTypeInt", "rAAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lkotlin/ParameterName;", "destination", "", "getRAAction", "()Lkotlin/jvm/functions/Function1;", "setRAAction", "(Lkotlin/jvm/functions/Function1;)V", "analyticsTracker", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "getAnalyticsTracker", "()Lkotlin/jvm/functions/Function2;", "setAnalyticsTracker", "(Lkotlin/jvm/functions/Function2;)V", "cardTrackingContent", "getCardTrackingContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "setCardTrackingContent", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;)V", "imageData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getImageData", "setImageData", "bundleBannerContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "getBundleBannerContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "setBundleBannerContent", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;)V", "premierBannerUIContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "getPremierBannerUIContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "setPremierBannerUIContent", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;)V", "self", "parkId", "waitTimeHeader", "waitTime", ProgressData.KEY, "primaryCTA", "secondaryCTA", "status", "footer", "footerInfo", PositionData.KEY, "virtualQueueProgressStatus", "vqProgressContentId", "progressState", "price", "determineMetaTierLevel", "image", "trackingContent", "clickTypeInfo", "viewType", "withThumbnail", "spannableName", "spannableHelperHeader", "helperHeaderSpan", "spannableItemDescription", "build", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder implements Serializable {
        public static final int $stable = 8;

        @Nullable
        private String activityType;

        @Nullable
        private String activityTypeAccessibilityLabel;

        @Nullable
        private String activityTypeIcon;

        @Nullable
        private Map<String, String> analyticsContext;

        @Nullable
        private Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTracker;

        @Nullable
        private String avatarURL;

        @Nullable
        private BottomDescription bottomDescription;

        @Nullable
        private RecommenderLLBundleContent bundleBannerContent;

        @Nullable
        private String cardAccessibilityHint;

        @Nullable
        private String cardAccessibilityLabel;

        @Nullable
        private RecommenderTrackingContent cardTrackingContent;

        @Nullable
        private String cuisine;

        @Nullable
        private String dashboardImageType;

        @Nullable
        private String dashboardImageUrl;

        @Nullable
        private String detailsDeepLinkURL;

        @Nullable
        private String disclaimerPolicyAccessibilityLabel;

        @Nullable
        private String ellipsesMenuButtonAccessibilityLabel;

        @Nullable
        private Date endDate;

        @Nullable
        private String endTime;

        @Nullable
        private String endTimeHeader;

        @Nullable
        private Facility facility;

        @Nullable
        private String facilityId;

        @Nullable
        private List<StatusInfo> footers;

        @Nullable
        private String forecastedWaitTime;

        @Nullable
        private String forecastedWaitTimeHeader;

        @Nullable
        private String guestAvatarAccessibilityHint;

        @Nullable
        private String guestAvatarAccessibilityLabel;

        @Nullable
        private List<? extends Guest> guestList;
        private boolean hasWhyThis;
        private boolean heightConsiderationsSelected;

        @Nullable
        private Spannable helperHeader;
        private boolean hideImage;

        @Nullable
        private Boolean hideLocationHeader;

        @Nullable
        private Boolean hideParkPass;
        public String id;

        @Nullable
        private Map<String, MediaFileData> imageData;
        private boolean isExistingPlanItem;
        private boolean isMustDo;
        private boolean isRecommendedActivityItem;

        @Nullable
        private Spannable itemDescription;

        @Nullable
        private Spannable itemName;

        @Nullable
        private String itemType;

        @Nullable
        private ItineraryItem itineraryItem;

        @Nullable
        private String land;

        @Nullable
        private Map<String, ? extends Link> links;

        @Nullable
        private String loadingMessage;

        @Nullable
        private String park;
        private int partySize;

        @Nullable
        private String planDetailsAccessibilityLabel;

        @Nullable
        private RecommenderPremierPassBannerContent premierBannerUIContent;

        @Nullable
        private String pricePerGuest;

        @Nullable
        private Action primaryCTAAction;

        @Nullable
        private String primaryCTALabel;

        @Nullable
        private DeepLinkNavigationEntry primaryDeepLink;
        private int progressBarProgress;

        @Nullable
        private String recommendedActivityParkId;

        @Nullable
        private String recommendedActivityType;

        @Nullable
        private String recommendedArrivalHeader;

        @Nullable
        private String recommendedArrivalTime;

        @Nullable
        private RecommenderIndicatorType recommenderIndicatorType;

        @Nullable
        private RecommenderRAContent recommenderRAActivityContent;

        @Nullable
        private List<SList1.Builder> sListItems;

        @Nullable
        private String secondaryCTALabel;

        @Nullable
        private DeepLinkNavigationEntry secondaryDeepLink;
        private boolean showAccessibilitySelected;
        private boolean showRecommendationBackground;

        @Nullable
        private String showtimeReservationTime;

        @Nullable
        private String showtimeReservationTimeHeader;

        @Nullable
        private Date startDate;

        @Nullable
        private String startTime;

        @Nullable
        private String startTimeHeader;

        @Nullable
        private String statusDescription;

        @Nullable
        private String statusImageURL;

        @Nullable
        private Spanned statusTextIcon;

        @Nullable
        private List<StatusInfo> statuses;

        @Nullable
        private List<? extends SubMenuType> submenuTypes;

        @Nullable
        private MAAssetType thumbnail;

        @Nullable
        private String viewingArea;

        @Nullable
        private String virtualQueueProgressContentId;

        @Nullable
        private String whyThisDescription;

        @NotNull
        private String name = "";
        private int virtualQueueProgressState = -1;
        private int priorityLevel = PriorityOrderConstantsGenieCards.DEFAULT_ORDER_LEVEL;
        private int metaTierLevel = MetaTierConstantsGenieCards.INSTANCE.getDEFAULT();
        private int viewTypeInt = RecommenderConstants.RECOMMENDER_VIEW_TYPE;

        @NotNull
        private Function1<? super Action.DeepLink, Unit> rAAction = new Function1() { // from class: n50.c
            public final Object invoke(Object obj) {
                return UIRecommenderItem.Builder.rAAction$lambda$0((Action.DeepLink) obj);
            }
        };

        public static /* synthetic */ Builder primaryCTA$default(Builder builder, String str, DeepLinkNavigationEntry deepLinkNavigationEntry, int i, Object obj) {
            if ((i & 2) != 0) {
                deepLinkNavigationEntry = null;
            }
            return builder.primaryCTA(str, deepLinkNavigationEntry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit rAAction$lambda$0(Action.DeepLink deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, "it");
            return Unit.INSTANCE;
        }

        public static /* synthetic */ Builder secondaryCTA$default(Builder builder, String str, DeepLinkNavigationEntry deepLinkNavigationEntry, int i, Object obj) {
            if ((i & 2) != 0) {
                deepLinkNavigationEntry = null;
            }
            return builder.secondaryCTA(str, deepLinkNavigationEntry);
        }

        public static /* synthetic */ Builder virtualQueueProgressStatus$default(Builder builder, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            return builder.virtualQueueProgressStatus(str, i);
        }

        @NotNull
        public final Builder activityType(@Nullable String activityType) {
            this.activityType = activityType;
            return this;
        }

        @NotNull
        public final Builder activityTypeAccessibilityLabel(@Nullable String activityTypeAccessibilityLabel) {
            this.activityTypeAccessibilityLabel = activityTypeAccessibilityLabel;
            return this;
        }

        @NotNull
        public final Builder activityTypeIcon(@Nullable String activityTypeIcon) {
            this.activityTypeIcon = activityTypeIcon;
            return this;
        }

        @NotNull
        public final Builder analyticsContext(@Nullable Map<String, String> analyticsContext) {
            this.analyticsContext = analyticsContext;
            return this;
        }

        @NotNull
        public final Builder avatarURL(@Nullable String avatarURL) {
            this.avatarURL = avatarURL;
            return this;
        }

        @NotNull
        public final Builder bottomDescription(@Nullable BottomDescription bottomDescription) {
            this.bottomDescription = bottomDescription;
            return this;
        }

        @NotNull
        public final UIRecommenderItem build() {
            return new UIRecommenderItem(this, null);
        }

        @NotNull
        public final Builder bundleBannerContent(@NotNull RecommenderLLBundleContent bundleBannerContent) {
            Intrinsics.checkNotNullParameter(bundleBannerContent, "bundleBannerContent");
            this.bundleBannerContent = bundleBannerContent;
            return this;
        }

        @NotNull
        public final Builder cardAccessibilityHint(@Nullable String cardAccessibilityHint) {
            this.cardAccessibilityHint = cardAccessibilityHint;
            return this;
        }

        @NotNull
        public final Builder cardAccessibilityLabel(@Nullable String cardAccessibilityLabel) {
            this.cardAccessibilityLabel = cardAccessibilityLabel;
            return this;
        }

        @NotNull
        public final Builder cuisine(@Nullable String cuisine) {
            this.cuisine = cuisine;
            return this;
        }

        @NotNull
        public final Builder dashboardImageType(@Nullable String dashboardImageType) {
            this.dashboardImageType = dashboardImageType;
            return this;
        }

        @NotNull
        public final Builder dashboardImageUrl(@Nullable String dashboardImageUrl) {
            this.dashboardImageUrl = dashboardImageUrl;
            return this;
        }

        @NotNull
        public final Builder detailsDeepLinkURL(@Nullable String detailsDeepLinkURL) {
            this.detailsDeepLinkURL = detailsDeepLinkURL;
            return this;
        }

        @NotNull
        public final Builder disclaimerPolicyAccessibilityLabel(@Nullable String disclaimerPolicyAccessibilityLabel) {
            this.disclaimerPolicyAccessibilityLabel = disclaimerPolicyAccessibilityLabel;
            return this;
        }

        @NotNull
        public final Builder ellipsesMenuButtonAccessibilityLabel(@Nullable String ellipsesMenuButtonAccessibilityLabel) {
            this.ellipsesMenuButtonAccessibilityLabel = ellipsesMenuButtonAccessibilityLabel;
            return this;
        }

        @NotNull
        public final Builder endDate(@Nullable Date endDate) {
            this.endDate = endDate;
            return this;
        }

        @NotNull
        public final Builder endTime(@Nullable String endTime) {
            this.endTime = endTime;
            return this;
        }

        @NotNull
        public final Builder endTimeHeader(@Nullable String endTimeHeader) {
            this.endTimeHeader = endTimeHeader;
            return this;
        }

        @NotNull
        public final Builder facility(@Nullable Facility facility) {
            this.facility = facility;
            return this;
        }

        @NotNull
        public final Builder facilityId(@Nullable String facilityId) {
            this.facilityId = facilityId;
            return this;
        }

        @NotNull
        public final Builder footer(@NotNull StatusInfo footerInfo) {
            Intrinsics.checkNotNullParameter(footerInfo, "footerInfo");
            if (this.footers == null) {
                this.footers = new ArrayList();
            }
            List<StatusInfo> list = this.footers;
            if (list != null) {
                list.add(footerInfo);
            }
            return this;
        }

        @NotNull
        public final Builder footers(@Nullable List<StatusInfo> footers) {
            this.footers = footers;
            return this;
        }

        @Nullable
        public final String getActivityType() {
            return this.activityType;
        }

        @Nullable
        public final String getActivityTypeAccessibilityLabel() {
            return this.activityTypeAccessibilityLabel;
        }

        @Nullable
        public final String getActivityTypeIcon() {
            return this.activityTypeIcon;
        }

        @Nullable
        public final Map<String, String> getAnalyticsContext() {
            return this.analyticsContext;
        }

        @Nullable
        public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> getAnalyticsTracker() {
            return this.analyticsTracker;
        }

        @Nullable
        public final String getAvatarURL() {
            return this.avatarURL;
        }

        @Nullable
        public final BottomDescription getBottomDescription() {
            return this.bottomDescription;
        }

        @Nullable
        public final RecommenderLLBundleContent getBundleBannerContent() {
            return this.bundleBannerContent;
        }

        @Nullable
        public final String getCardAccessibilityHint() {
            return this.cardAccessibilityHint;
        }

        @Nullable
        public final String getCardAccessibilityLabel() {
            return this.cardAccessibilityLabel;
        }

        @Nullable
        public final RecommenderTrackingContent getCardTrackingContent() {
            return this.cardTrackingContent;
        }

        @Nullable
        public final String getCuisine() {
            return this.cuisine;
        }

        @Nullable
        public final String getDashboardImageType() {
            return this.dashboardImageType;
        }

        @Nullable
        public final String getDashboardImageUrl() {
            return this.dashboardImageUrl;
        }

        @Nullable
        public final String getDetailsDeepLinkURL() {
            return this.detailsDeepLinkURL;
        }

        @Nullable
        public final String getDisclaimerPolicyAccessibilityLabel() {
            return this.disclaimerPolicyAccessibilityLabel;
        }

        @Nullable
        public final String getEllipsesMenuButtonAccessibilityLabel() {
            return this.ellipsesMenuButtonAccessibilityLabel;
        }

        @Nullable
        public final Date getEndDate() {
            return this.endDate;
        }

        @Nullable
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        public final String getEndTimeHeader() {
            return this.endTimeHeader;
        }

        @Nullable
        public final Facility getFacility() {
            return this.facility;
        }

        @Nullable
        public final String getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        public final List<StatusInfo> getFooters() {
            return this.footers;
        }

        @Nullable
        public final String getForecastedWaitTime() {
            return this.forecastedWaitTime;
        }

        @Nullable
        public final String getForecastedWaitTimeHeader() {
            return this.forecastedWaitTimeHeader;
        }

        @Nullable
        public final String getGuestAvatarAccessibilityHint() {
            return this.guestAvatarAccessibilityHint;
        }

        @Nullable
        public final String getGuestAvatarAccessibilityLabel() {
            return this.guestAvatarAccessibilityLabel;
        }

        @Nullable
        public final List<Guest> getGuestList() {
            return this.guestList;
        }

        public final boolean getHasWhyThis() {
            return this.hasWhyThis;
        }

        public final boolean getHeightConsiderationsSelected() {
            return this.heightConsiderationsSelected;
        }

        @Nullable
        public final Spannable getHelperHeader() {
            return this.helperHeader;
        }

        public final boolean getHideImage() {
            return this.hideImage;
        }

        @Nullable
        public final Boolean getHideLocationHeader() {
            return this.hideLocationHeader;
        }

        @Nullable
        public final Boolean getHideParkPass() {
            return this.hideParkPass;
        }

        @NotNull
        public final String getId() {
            String str = this.id;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException(RecommenderConstants.ID);
            return null;
        }

        @Nullable
        public final Map<String, MediaFileData> getImageData() {
            return this.imageData;
        }

        @Nullable
        public final Spannable getItemDescription() {
            return this.itemDescription;
        }

        @Nullable
        public final Spannable getItemName() {
            return this.itemName;
        }

        @Nullable
        public final String getItemType() {
            return this.itemType;
        }

        @Nullable
        public final ItineraryItem getItineraryItem() {
            return this.itineraryItem;
        }

        @Nullable
        public final String getLand() {
            return this.land;
        }

        @Nullable
        public final Map<String, Link> getLinks() {
            return this.links;
        }

        @Nullable
        public final String getLoadingMessage() {
            return this.loadingMessage;
        }

        public final int getMetaTierLevel() {
            return this.metaTierLevel;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getPark() {
            return this.park;
        }

        public final int getPartySize() {
            return this.partySize;
        }

        @Nullable
        public final String getPlanDetailsAccessibilityLabel() {
            return this.planDetailsAccessibilityLabel;
        }

        @Nullable
        public final RecommenderPremierPassBannerContent getPremierBannerUIContent() {
            return this.premierBannerUIContent;
        }

        @Nullable
        public final String getPricePerGuest() {
            return this.pricePerGuest;
        }

        @Nullable
        public final Action getPrimaryCTAAction() {
            return this.primaryCTAAction;
        }

        @Nullable
        public final String getPrimaryCTALabel() {
            return this.primaryCTALabel;
        }

        @Nullable
        public final DeepLinkNavigationEntry getPrimaryDeepLink() {
            return this.primaryDeepLink;
        }

        public final int getPriorityLevel() {
            return this.priorityLevel;
        }

        public final int getProgressBarProgress() {
            return this.progressBarProgress;
        }

        @NotNull
        public final Function1<Action.DeepLink, Unit> getRAAction() {
            return this.rAAction;
        }

        @Nullable
        public final String getRecommendedActivityParkId() {
            return this.recommendedActivityParkId;
        }

        @Nullable
        public final String getRecommendedActivityType() {
            return this.recommendedActivityType;
        }

        @Nullable
        public final String getRecommendedArrivalHeader() {
            return this.recommendedArrivalHeader;
        }

        @Nullable
        public final String getRecommendedArrivalTime() {
            return this.recommendedArrivalTime;
        }

        @Nullable
        public final RecommenderIndicatorType getRecommenderIndicatorType() {
            return this.recommenderIndicatorType;
        }

        @Nullable
        public final RecommenderRAContent getRecommenderRAActivityContent() {
            return this.recommenderRAActivityContent;
        }

        @Nullable
        public final List<SList1.Builder> getSListItems() {
            return this.sListItems;
        }

        @Nullable
        public final String getSecondaryCTALabel() {
            return this.secondaryCTALabel;
        }

        @Nullable
        public final DeepLinkNavigationEntry getSecondaryDeepLink() {
            return this.secondaryDeepLink;
        }

        public final boolean getShowAccessibilitySelected() {
            return this.showAccessibilitySelected;
        }

        public final boolean getShowRecommendationBackground() {
            return this.showRecommendationBackground;
        }

        @Nullable
        public final String getShowtimeReservationTime() {
            return this.showtimeReservationTime;
        }

        @Nullable
        public final String getShowtimeReservationTimeHeader() {
            return this.showtimeReservationTimeHeader;
        }

        @Nullable
        public final Date getStartDate() {
            return this.startDate;
        }

        @Nullable
        public final String getStartTime() {
            return this.startTime;
        }

        @Nullable
        public final String getStartTimeHeader() {
            return this.startTimeHeader;
        }

        @Nullable
        public final String getStatusDescription() {
            return this.statusDescription;
        }

        @Nullable
        public final String getStatusImageURL() {
            return this.statusImageURL;
        }

        @Nullable
        public final Spanned getStatusTextIcon() {
            return this.statusTextIcon;
        }

        @Nullable
        public final List<StatusInfo> getStatuses() {
            return this.statuses;
        }

        @Nullable
        public final List<SubMenuType> getSubmenuTypes() {
            return this.submenuTypes;
        }

        @Nullable
        public final MAAssetType getThumbnail() {
            return this.thumbnail;
        }

        public final int getViewTypeInt() {
            return this.viewTypeInt;
        }

        @Nullable
        public final String getViewingArea() {
            return this.viewingArea;
        }

        @Nullable
        public final String getVirtualQueueProgressContentId() {
            return this.virtualQueueProgressContentId;
        }

        public final int getVirtualQueueProgressState() {
            return this.virtualQueueProgressState;
        }

        @Nullable
        public final String getWhyThisDescription() {
            return this.whyThisDescription;
        }

        @NotNull
        public final Builder guestAvatarAccessibilityHint(@Nullable String guestAvatarAccessibilityHint) {
            this.guestAvatarAccessibilityHint = guestAvatarAccessibilityHint;
            return this;
        }

        @NotNull
        public final Builder guestAvatarAccessibilityLabel(@Nullable String guestAvatarAccessibilityLabel) {
            this.guestAvatarAccessibilityLabel = guestAvatarAccessibilityLabel;
            return this;
        }

        @NotNull
        public final Builder guestList(@Nullable List<? extends Guest> guestList) {
            this.guestList = guestList;
            return this;
        }

        @NotNull
        public final Builder hasWhyThis(boolean hasWhyThis) {
            this.hasWhyThis = hasWhyThis;
            return this;
        }

        @NotNull
        public final Builder heightConsiderationsSelected(boolean heightConsiderationsSelected) {
            this.heightConsiderationsSelected = heightConsiderationsSelected;
            return this;
        }

        @NotNull
        public final Builder hideImage(boolean hideImage) {
            this.hideImage = hideImage;
            return this;
        }

        @NotNull
        public final Builder hideLocationHeader(boolean hideLocationHeader) {
            this.hideLocationHeader = Boolean.valueOf(hideLocationHeader);
            return this;
        }

        @NotNull
        public final Builder hideParkPass(boolean hideParkPass) {
            this.hideParkPass = Boolean.valueOf(hideParkPass);
            return this;
        }

        @NotNull
        public final Builder id(@NotNull String id) {
            Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
            setId(id);
            return this;
        }

        @NotNull
        public final Builder imageData(@NotNull Map<String, MediaFileData> image) {
            Intrinsics.checkNotNullParameter(image, "image");
            this.imageData = image;
            return this;
        }

        /* JADX INFO: renamed from: isExistingPlanItem, reason: from getter */
        public final boolean getIsExistingPlanItem() {
            return this.isExistingPlanItem;
        }

        /* JADX INFO: renamed from: isMustDo, reason: from getter */
        public final boolean getIsMustDo() {
            return this.isMustDo;
        }

        /* JADX INFO: renamed from: isRecommendedActivityItem, reason: from getter */
        public final boolean getIsRecommendedActivityItem() {
            return this.isRecommendedActivityItem;
        }

        @NotNull
        public final Builder itemType(@Nullable String itemType) {
            this.itemType = itemType;
            return this;
        }

        @NotNull
        public final Builder itineraryItem(@Nullable ItineraryItem itineraryItem) {
            this.itineraryItem = itineraryItem;
            return this;
        }

        @NotNull
        public final Builder land(@Nullable String land) {
            this.land = land;
            return this;
        }

        @NotNull
        public final Builder links(@Nullable Map<String, ? extends Link> links) {
            this.links = links;
            return this;
        }

        @NotNull
        public final Builder loadingMessage(@Nullable String loadingMessage) {
            this.loadingMessage = loadingMessage;
            return this;
        }

        @NotNull
        public final Builder metaTierLevel(int determineMetaTierLevel) {
            this.metaTierLevel = determineMetaTierLevel;
            return this;
        }

        @NotNull
        public final Builder name(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, RecommenderThemerConstants.NAME);
            this.name = name;
            return this;
        }

        @NotNull
        public final Builder park(@Nullable String park) {
            this.park = park;
            return this;
        }

        @NotNull
        public final Builder partySize(int partySize) {
            this.partySize = partySize;
            return this;
        }

        @NotNull
        public final Builder planDetailsAccessibilityLabel(@Nullable String planDetailsAccessibilityLabel) {
            this.planDetailsAccessibilityLabel = planDetailsAccessibilityLabel;
            return this;
        }

        @NotNull
        public final Builder premierBannerUIContent(@NotNull RecommenderPremierPassBannerContent premierBannerUIContent) {
            Intrinsics.checkNotNullParameter(premierBannerUIContent, "premierBannerUIContent");
            this.premierBannerUIContent = premierBannerUIContent;
            return this;
        }

        @NotNull
        public final Builder pricePerGuest(@Nullable String price) {
            this.pricePerGuest = price;
            return this;
        }

        @NotNull
        public final Builder primaryCTA(@Nullable String primaryCTALabel, @Nullable DeepLinkNavigationEntry primaryDeepLink) {
            this.primaryCTALabel = primaryCTALabel;
            this.primaryDeepLink = primaryDeepLink;
            return this;
        }

        @NotNull
        public final Builder priorityLevel(int priorityLevel) {
            this.priorityLevel = priorityLevel;
            return this;
        }

        @NotNull
        public final Builder progressBarProgress(int progress) {
            this.progressBarProgress = progress;
            return this;
        }

        @NotNull
        public final Builder recommendedActivityParkId(@Nullable String parkId) {
            this.recommendedActivityParkId = parkId;
            return this;
        }

        @NotNull
        public final Builder recommendedActivityType(@Nullable String recommendedActivityType) {
            this.recommendedActivityType = recommendedActivityType;
            return this;
        }

        @NotNull
        public final Builder recommendedArrivalHeader(@Nullable String recommendedArrivalHeader) {
            this.recommendedArrivalHeader = recommendedArrivalHeader;
            return this;
        }

        @NotNull
        public final Builder recommendedArrivalTime(@Nullable String recommendedArrivalTime) {
            this.recommendedArrivalTime = recommendedArrivalTime;
            return this;
        }

        @NotNull
        public final Builder recommenderRAActivityContent(@NotNull RecommenderRAContent recommenderRAActivityContent) {
            Intrinsics.checkNotNullParameter(recommenderRAActivityContent, "recommenderRAActivityContent");
            this.recommenderRAActivityContent = recommenderRAActivityContent;
            return this;
        }

        @NotNull
        public final Builder sListItems(@Nullable List<SList1.Builder> sListItems) {
            this.sListItems = sListItems;
            return this;
        }

        @NotNull
        public final Builder secondaryCTA(@Nullable String secondaryCTALabel, @Nullable DeepLinkNavigationEntry secondaryDeepLink) {
            this.secondaryCTALabel = secondaryCTALabel;
            this.secondaryDeepLink = secondaryDeepLink;
            return this;
        }

        @NotNull
        public final Builder self() {
            return this;
        }

        public final void setActivityType(@Nullable String str) {
            this.activityType = str;
        }

        public final void setActivityTypeAccessibilityLabel(@Nullable String str) {
            this.activityTypeAccessibilityLabel = str;
        }

        public final void setActivityTypeIcon(@Nullable String str) {
            this.activityTypeIcon = str;
        }

        public final void setAnalyticsContext(@Nullable Map<String, String> map) {
            this.analyticsContext = map;
        }

        /* JADX INFO: renamed from: setAnalyticsTracker, reason: collision with other method in class */
        public final void m151setAnalyticsTracker(@Nullable Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function2) {
            this.analyticsTracker = function2;
        }

        public final void setAvatarURL(@Nullable String str) {
            this.avatarURL = str;
        }

        public final void setBottomDescription(@Nullable BottomDescription bottomDescription) {
            this.bottomDescription = bottomDescription;
        }

        public final void setBundleBannerContent(@Nullable RecommenderLLBundleContent recommenderLLBundleContent) {
            this.bundleBannerContent = recommenderLLBundleContent;
        }

        public final void setCardAccessibilityHint(@Nullable String str) {
            this.cardAccessibilityHint = str;
        }

        public final void setCardAccessibilityLabel(@Nullable String str) {
            this.cardAccessibilityLabel = str;
        }

        /* JADX INFO: renamed from: setCardTrackingContent, reason: collision with other method in class */
        public final void m152setCardTrackingContent(@Nullable RecommenderTrackingContent recommenderTrackingContent) {
            this.cardTrackingContent = recommenderTrackingContent;
        }

        public final void setCuisine(@Nullable String str) {
            this.cuisine = str;
        }

        public final void setDashboardImageType(@Nullable String str) {
            this.dashboardImageType = str;
        }

        public final void setDashboardImageUrl(@Nullable String str) {
            this.dashboardImageUrl = str;
        }

        public final void setDetailsDeepLinkURL(@Nullable String str) {
            this.detailsDeepLinkURL = str;
        }

        public final void setDisclaimerPolicyAccessibilityLabel(@Nullable String str) {
            this.disclaimerPolicyAccessibilityLabel = str;
        }

        public final void setEllipsesMenuButtonAccessibilityLabel(@Nullable String str) {
            this.ellipsesMenuButtonAccessibilityLabel = str;
        }

        public final void setEndDate(@Nullable Date date) {
            this.endDate = date;
        }

        public final void setEndTime(@Nullable String str) {
            this.endTime = str;
        }

        public final void setEndTimeHeader(@Nullable String str) {
            this.endTimeHeader = str;
        }

        public final void setExistingPlanItem(boolean z) {
            this.isExistingPlanItem = z;
        }

        public final void setFacility(@Nullable Facility facility) {
            this.facility = facility;
        }

        public final void setFacilityId(@Nullable String str) {
            this.facilityId = str;
        }

        public final void setFooters(@Nullable List<StatusInfo> list) {
            this.footers = list;
        }

        public final void setForecastedWaitTime(@Nullable String str) {
            this.forecastedWaitTime = str;
        }

        public final void setForecastedWaitTimeHeader(@Nullable String str) {
            this.forecastedWaitTimeHeader = str;
        }

        public final void setGuestAvatarAccessibilityHint(@Nullable String str) {
            this.guestAvatarAccessibilityHint = str;
        }

        public final void setGuestAvatarAccessibilityLabel(@Nullable String str) {
            this.guestAvatarAccessibilityLabel = str;
        }

        public final void setGuestList(@Nullable List<? extends Guest> list) {
            this.guestList = list;
        }

        public final void setHasWhyThis(boolean z) {
            this.hasWhyThis = z;
        }

        public final void setHeightConsiderationsSelected(boolean z) {
            this.heightConsiderationsSelected = z;
        }

        public final void setHelperHeader(@Nullable Spannable spannable) {
            this.helperHeader = spannable;
        }

        public final void setHideImage(boolean z) {
            this.hideImage = z;
        }

        public final void setHideLocationHeader(@Nullable Boolean bool) {
            this.hideLocationHeader = bool;
        }

        public final void setHideParkPass(@Nullable Boolean bool) {
            this.hideParkPass = bool;
        }

        public final void setId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.id = str;
        }

        public final void setImageData(@Nullable Map<String, MediaFileData> map) {
            this.imageData = map;
        }

        public final void setItemDescription(@Nullable Spannable spannable) {
            this.itemDescription = spannable;
        }

        public final void setItemName(@Nullable Spannable spannable) {
            this.itemName = spannable;
        }

        public final void setItemType(@Nullable String str) {
            this.itemType = str;
        }

        public final void setItineraryItem(@Nullable ItineraryItem itineraryItem) {
            this.itineraryItem = itineraryItem;
        }

        public final void setLand(@Nullable String str) {
            this.land = str;
        }

        public final void setLinks(@Nullable Map<String, ? extends Link> map) {
            this.links = map;
        }

        public final void setLoadingMessage(@Nullable String str) {
            this.loadingMessage = str;
        }

        public final void setMetaTierLevel(int i) {
            this.metaTierLevel = i;
        }

        public final void setMustDo(boolean z) {
            this.isMustDo = z;
        }

        public final void setName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final void setPark(@Nullable String str) {
            this.park = str;
        }

        public final void setPartySize(int i) {
            this.partySize = i;
        }

        public final void setPlanDetailsAccessibilityLabel(@Nullable String str) {
            this.planDetailsAccessibilityLabel = str;
        }

        public final void setPremierBannerUIContent(@Nullable RecommenderPremierPassBannerContent recommenderPremierPassBannerContent) {
            this.premierBannerUIContent = recommenderPremierPassBannerContent;
        }

        public final void setPricePerGuest(@Nullable String str) {
            this.pricePerGuest = str;
        }

        public final void setPrimaryCTAAction(@Nullable Action action) {
            this.primaryCTAAction = action;
        }

        public final void setPrimaryCTALabel(@Nullable String str) {
            this.primaryCTALabel = str;
        }

        public final void setPrimaryDeepLink(@Nullable DeepLinkNavigationEntry deepLinkNavigationEntry) {
            this.primaryDeepLink = deepLinkNavigationEntry;
        }

        public final void setPriorityLevel(int i) {
            this.priorityLevel = i;
        }

        public final void setProgressBarProgress(int i) {
            this.progressBarProgress = i;
        }

        /* JADX INFO: renamed from: setRAAction, reason: collision with other method in class */
        public final void m153setRAAction(@NotNull Function1<? super Action.DeepLink, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.rAAction = function1;
        }

        public final void setRecommendedActivityItem(boolean z) {
            this.isRecommendedActivityItem = z;
        }

        public final void setRecommendedActivityParkId(@Nullable String str) {
            this.recommendedActivityParkId = str;
        }

        public final void setRecommendedActivityType(@Nullable String str) {
            this.recommendedActivityType = str;
        }

        public final void setRecommendedArrivalHeader(@Nullable String str) {
            this.recommendedArrivalHeader = str;
        }

        public final void setRecommendedArrivalTime(@Nullable String str) {
            this.recommendedArrivalTime = str;
        }

        public final void setRecommenderIndicatorType(@Nullable RecommenderIndicatorType recommenderIndicatorType) {
            this.recommenderIndicatorType = recommenderIndicatorType;
        }

        public final void setRecommenderRAActivityContent(@Nullable RecommenderRAContent recommenderRAContent) {
            this.recommenderRAActivityContent = recommenderRAContent;
        }

        public final void setSListItems(@Nullable List<SList1.Builder> list) {
            this.sListItems = list;
        }

        public final void setSecondaryCTALabel(@Nullable String str) {
            this.secondaryCTALabel = str;
        }

        public final void setSecondaryDeepLink(@Nullable DeepLinkNavigationEntry deepLinkNavigationEntry) {
            this.secondaryDeepLink = deepLinkNavigationEntry;
        }

        public final void setShowAccessibilitySelected(boolean z) {
            this.showAccessibilitySelected = z;
        }

        public final void setShowRecommendationBackground(boolean z) {
            this.showRecommendationBackground = z;
        }

        public final void setShowtimeReservationTime(@Nullable String str) {
            this.showtimeReservationTime = str;
        }

        public final void setShowtimeReservationTimeHeader(@Nullable String str) {
            this.showtimeReservationTimeHeader = str;
        }

        public final void setStartDate(@Nullable Date date) {
            this.startDate = date;
        }

        public final void setStartTime(@Nullable String str) {
            this.startTime = str;
        }

        public final void setStartTimeHeader(@Nullable String str) {
            this.startTimeHeader = str;
        }

        public final void setStatusDescription(@Nullable String str) {
            this.statusDescription = str;
        }

        public final void setStatusImageURL(@Nullable String str) {
            this.statusImageURL = str;
        }

        public final void setStatusTextIcon(@Nullable Spanned spanned) {
            this.statusTextIcon = spanned;
        }

        public final void setStatuses(@Nullable List<StatusInfo> list) {
            this.statuses = list;
        }

        public final void setSubmenuTypes(@Nullable List<? extends SubMenuType> list) {
            this.submenuTypes = list;
        }

        public final void setThumbnail(@Nullable MAAssetType mAAssetType) {
            this.thumbnail = mAAssetType;
        }

        public final void setViewTypeInt(int i) {
            this.viewTypeInt = i;
        }

        public final void setViewingArea(@Nullable String str) {
            this.viewingArea = str;
        }

        public final void setVirtualQueueProgressContentId(@Nullable String str) {
            this.virtualQueueProgressContentId = str;
        }

        public final void setVirtualQueueProgressState(int i) {
            this.virtualQueueProgressState = i;
        }

        public final void setWhyThisDescription(@Nullable String str) {
            this.whyThisDescription = str;
        }

        @NotNull
        public final Builder showAccessibilitySelected(boolean showAccessibilitySelected) {
            this.showAccessibilitySelected = showAccessibilitySelected;
            return this;
        }

        @NotNull
        public final Builder showRecommendationBackground(boolean showRecommendationBackground) {
            this.showRecommendationBackground = showRecommendationBackground;
            return this;
        }

        @NotNull
        public final Builder showtimeReservationTime(@Nullable String showtimeReservationTime) {
            this.showtimeReservationTime = showtimeReservationTime;
            return this;
        }

        @NotNull
        public final Builder showtimeReservationTimeHeader(@Nullable String showtimeReservationTimeHeader) {
            this.showtimeReservationTimeHeader = showtimeReservationTimeHeader;
            return this;
        }

        @NotNull
        public final Builder spannableHelperHeader(@NotNull Spannable helperHeaderSpan) {
            Intrinsics.checkNotNullParameter(helperHeaderSpan, "helperHeaderSpan");
            this.helperHeader = helperHeaderSpan;
            return this;
        }

        @NotNull
        public final Builder spannableItemDescription(@Nullable Spannable itemDescription) {
            this.itemDescription = itemDescription;
            return this;
        }

        @NotNull
        public final Builder spannableName(@NotNull Spannable itemName) {
            Intrinsics.checkNotNullParameter(itemName, "itemName");
            this.itemName = itemName;
            return this;
        }

        @NotNull
        public final Builder startDate(@Nullable Date startDate) {
            this.startDate = startDate;
            return this;
        }

        @NotNull
        public final Builder startTime(@Nullable String startTime) {
            this.startTime = startTime;
            return this;
        }

        @NotNull
        public final Builder startTimeHeader(@Nullable String startTimeHeader) {
            this.startTimeHeader = startTimeHeader;
            return this;
        }

        @NotNull
        public final Builder status(@NotNull StatusInfo status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (this.statuses == null) {
                this.statuses = new ArrayList();
            }
            List<StatusInfo> list = this.statuses;
            if (list != null) {
                list.add(status);
            }
            return this;
        }

        @NotNull
        public final Builder statusDescription(@Nullable String statusDescription) {
            this.statusDescription = statusDescription;
            return this;
        }

        @NotNull
        public final Builder statusImageURL(@Nullable String statusImageURL) {
            this.statusImageURL = statusImageURL;
            return this;
        }

        @NotNull
        public final Builder statuses(@Nullable List<StatusInfo> statuses) {
            this.statuses = statuses;
            return this;
        }

        @NotNull
        public final Builder submenuTypes(@Nullable List<? extends SubMenuType> submenuTypes) {
            this.submenuTypes = submenuTypes;
            return this;
        }

        @NotNull
        public final Builder viewType(int viewType) {
            this.viewTypeInt = viewType;
            return this;
        }

        @NotNull
        public final Builder viewingArea(@Nullable String viewingArea) {
            this.viewingArea = viewingArea;
            return this;
        }

        @NotNull
        public final Builder virtualQueueProgressStatus(@Nullable String vqProgressContentId, int progressState) {
            this.virtualQueueProgressContentId = vqProgressContentId;
            this.virtualQueueProgressState = progressState;
            return this;
        }

        @NotNull
        public final Builder waitTime(@Nullable String forecastedWaitTime) {
            this.forecastedWaitTime = forecastedWaitTime;
            return this;
        }

        @NotNull
        public final Builder waitTimeHeader(@Nullable String forecastedWaitTimeHeader) {
            this.forecastedWaitTimeHeader = forecastedWaitTimeHeader;
            return this;
        }

        @NotNull
        public final Builder whyThisDescription(@Nullable String whyThisDescription) {
            this.whyThisDescription = whyThisDescription;
            return this;
        }

        @NotNull
        public final Builder withThumbnail(@NotNull MAAssetType thumbnail) {
            Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
            this.thumbnail = thumbnail;
            return this;
        }

        @NotNull
        public final Builder isExistingPlanItem(boolean isExistingPlanItem) {
            this.isExistingPlanItem = isExistingPlanItem;
            return this;
        }

        @NotNull
        public final Builder isMustDo(boolean isMustDo) {
            this.isMustDo = isMustDo;
            return this;
        }

        @NotNull
        public final Builder isRecommendedActivityItem(boolean isRecommendedActivityItem) {
            this.isRecommendedActivityItem = isRecommendedActivityItem;
            return this;
        }

        @NotNull
        public final Builder setAnalyticsTracker(@Nullable Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTracker) {
            this.analyticsTracker = analyticsTracker;
            return this;
        }

        @NotNull
        public final Builder setCardTrackingContent(@Nullable RecommenderTrackingContent trackingContent) {
            this.cardTrackingContent = trackingContent;
            return this;
        }

        @NotNull
        public final Builder setRAAction(@Nullable Function1<? super Action.DeepLink, Unit> rAAction) {
            if (rAAction != null) {
                this.rAAction = rAAction;
            }
            return this;
        }

        @NotNull
        public final Builder primaryCTA(@Nullable String primaryCTALabel, @NotNull Action primaryCTAAction) {
            Intrinsics.checkNotNullParameter(primaryCTAAction, "primaryCTAAction");
            this.primaryCTALabel = primaryCTALabel;
            this.primaryCTAAction = primaryCTAAction;
            return this;
        }

        @NotNull
        public final Builder footer(@NotNull StatusInfo footerInfo, int position) {
            Intrinsics.checkNotNullParameter(footerInfo, "footerInfo");
            if (this.footers == null) {
                this.footers = new ArrayList();
            }
            List<StatusInfo> list = this.footers;
            if (list != null) {
                list.add(position, footerInfo);
            }
            return this;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "Ljava/io/Serializable;", "<init>", "()V", "userAlertAnalyticsType", "", "getUserAlertAnalyticsType", "()Ljava/lang/String;", "setUserAlertAnalyticsType", "(Ljava/lang/String;)V", RecommenderThemerConstants.DESCRIPTION, "getDescription", "setDescription", "icon", "getIcon", "setIcon", "iconColor", "getIconColor", "setIconColor", "iconBackgroundColor", "getIconBackgroundColor", "setIconBackgroundColor", "prompt", "getPrompt", "setPrompt", "deepLink", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "getDeepLink", "()Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "setDeepLink", "(Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;)V", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "vqStatusUi", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo$VQStatusUi;", "getVqStatusUi", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo$VQStatusUi;", "setVqStatusUi", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo$VQStatusUi;)V", "VQStatusUi", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StatusInfo implements Serializable {
        public static final int $stable = 8;

        @Nullable
        private transient DeepLinkNavigationEntry deepLink;

        @Nullable
        private String description;

        @Nullable
        private String icon;

        @Nullable
        private String iconBackgroundColor;

        @Nullable
        private String iconColor;

        @Nullable
        private String phoneNumber;

        @Nullable
        private String prompt;

        @Nullable
        private String userAlertAnalyticsType;

        @Nullable
        private VQStatusUi vqStatusUi;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo$VQStatusUi;", "", "icon", "", RecommenderThemerConstants.DESCRIPTION, "Landroid/text/SpannableString;", "deepLink", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "<init>", "(Ljava/lang/String;Landroid/text/SpannableString;Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;)V", "getIcon", "()Ljava/lang/String;", "getDescription", "()Landroid/text/SpannableString;", "getDeepLink", "()Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class VQStatusUi {
            public static final int $stable = 8;

            @Nullable
            private final DeepLinkNavigationEntry deepLink;

            @Nullable
            private final SpannableString description;

            @Nullable
            private final String icon;

            public VQStatusUi() {
                this(null, null, null, 7, null);
            }

            public static /* synthetic */ VQStatusUi copy$default(VQStatusUi vQStatusUi, String str, SpannableString spannableString, DeepLinkNavigationEntry deepLinkNavigationEntry, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = vQStatusUi.icon;
                }
                if ((i & 2) != 0) {
                    spannableString = vQStatusUi.description;
                }
                if ((i & 4) != 0) {
                    deepLinkNavigationEntry = vQStatusUi.deepLink;
                }
                return vQStatusUi.copy(str, spannableString, deepLinkNavigationEntry);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getIcon() {
                return this.icon;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final SpannableString getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final DeepLinkNavigationEntry getDeepLink() {
                return this.deepLink;
            }

            @NotNull
            public final VQStatusUi copy(@Nullable String icon, @Nullable SpannableString description, @Nullable DeepLinkNavigationEntry deepLink) {
                return new VQStatusUi(icon, description, deepLink);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof VQStatusUi)) {
                    return false;
                }
                VQStatusUi vQStatusUi = (VQStatusUi) other;
                return Intrinsics.areEqual(this.icon, vQStatusUi.icon) && Intrinsics.areEqual(this.description, vQStatusUi.description) && Intrinsics.areEqual(this.deepLink, vQStatusUi.deepLink);
            }

            @Nullable
            public final DeepLinkNavigationEntry getDeepLink() {
                return this.deepLink;
            }

            @Nullable
            public final SpannableString getDescription() {
                return this.description;
            }

            @Nullable
            public final String getIcon() {
                return this.icon;
            }

            public int hashCode() {
                String str = this.icon;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                SpannableString spannableString = this.description;
                int iHashCode2 = (iHashCode + (spannableString == null ? 0 : spannableString.hashCode())) * 31;
                DeepLinkNavigationEntry deepLinkNavigationEntry = this.deepLink;
                return iHashCode2 + (deepLinkNavigationEntry != null ? deepLinkNavigationEntry.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                String str = this.icon;
                SpannableString spannableString = this.description;
                return "VQStatusUi(icon=" + str + ", description=" + ((Object) spannableString) + ", deepLink=" + this.deepLink + ")";
            }

            public VQStatusUi(@Nullable String str, @Nullable SpannableString spannableString, @Nullable DeepLinkNavigationEntry deepLinkNavigationEntry) {
                this.icon = str;
                this.description = spannableString;
                this.deepLink = deepLinkNavigationEntry;
            }

            public /* synthetic */ VQStatusUi(String str, SpannableString spannableString, DeepLinkNavigationEntry deepLinkNavigationEntry, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : spannableString, (i & 4) != 0 ? null : deepLinkNavigationEntry);
            }
        }

        @Nullable
        public final DeepLinkNavigationEntry getDeepLink() {
            return this.deepLink;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        @Nullable
        public final String getIconColor() {
            return this.iconColor;
        }

        @Nullable
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        @Nullable
        public final String getPrompt() {
            return this.prompt;
        }

        @Nullable
        public final String getUserAlertAnalyticsType() {
            return this.userAlertAnalyticsType;
        }

        @Nullable
        public final VQStatusUi getVqStatusUi() {
            return this.vqStatusUi;
        }

        public final void setDeepLink(@Nullable DeepLinkNavigationEntry deepLinkNavigationEntry) {
            this.deepLink = deepLinkNavigationEntry;
        }

        public final void setDescription(@Nullable String str) {
            this.description = str;
        }

        public final void setIcon(@Nullable String str) {
            this.icon = str;
        }

        public final void setIconBackgroundColor(@Nullable String str) {
            this.iconBackgroundColor = str;
        }

        public final void setIconColor(@Nullable String str) {
            this.iconColor = str;
        }

        public final void setPhoneNumber(@Nullable String str) {
            this.phoneNumber = str;
        }

        public final void setPrompt(@Nullable String str) {
            this.prompt = str;
        }

        public final void setUserAlertAnalyticsType(@Nullable String str) {
            this.userAlertAnalyticsType = str;
        }

        public final void setVqStatusUi(@Nullable VQStatusUi vQStatusUi) {
            this.vqStatusUi = vQStatusUi;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$UserAlertAnalyticsType;", "", "<init>", "(Ljava/lang/String;I)V", "CONFLICT", "UPSELL", "GENIE_PLUS", "MO_EXPIRED", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum UserAlertAnalyticsType {
        CONFLICT,
        UPSELL,
        GENIE_PLUS,
        MO_EXPIRED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<UserAlertAnalyticsType> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ UIRecommenderItem(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rAAction$lambda$0(Action.DeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "it");
        return Unit.INSTANCE;
    }

    public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof UIRecommenderItem)) {
            return false;
        }
        UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) other;
        return Intrinsics.areEqual(this.facilityId, uIRecommenderItem.facilityId) && Intrinsics.areEqual(this.avatarURL, uIRecommenderItem.avatarURL) && Intrinsics.areEqual(this.name, uIRecommenderItem.name) && Intrinsics.areEqual(this.itemName, uIRecommenderItem.itemName) && Intrinsics.areEqual(this.park, uIRecommenderItem.park) && Intrinsics.areEqual(this.land, uIRecommenderItem.land) && Intrinsics.areEqual(this.startDate, uIRecommenderItem.startDate) && Intrinsics.areEqual(this.endDate, uIRecommenderItem.endDate) && this.partySize == uIRecommenderItem.partySize && Intrinsics.areEqual(this.itineraryItem, uIRecommenderItem.itineraryItem) && Intrinsics.areEqual(this.facility, uIRecommenderItem.facility) && Intrinsics.areEqual(this.viewingArea, uIRecommenderItem.viewingArea) && Intrinsics.areEqual(this.cuisine, uIRecommenderItem.cuisine) && Intrinsics.areEqual(this.startTimeHeader, uIRecommenderItem.startTimeHeader) && Intrinsics.areEqual(this.startTime, uIRecommenderItem.startTime) && Intrinsics.areEqual(this.endTimeHeader, uIRecommenderItem.endTimeHeader) && Intrinsics.areEqual(this.endTime, uIRecommenderItem.endTime) && Intrinsics.areEqual(this.recommendedArrivalHeader, uIRecommenderItem.recommendedArrivalHeader) && Intrinsics.areEqual(this.helperHeader, uIRecommenderItem.helperHeader) && Intrinsics.areEqual(this.recommendedArrivalTime, uIRecommenderItem.recommendedArrivalTime) && Intrinsics.areEqual(this.forecastedWaitTimeHeader, uIRecommenderItem.forecastedWaitTimeHeader) && Intrinsics.areEqual(this.forecastedWaitTime, uIRecommenderItem.forecastedWaitTime) && Intrinsics.areEqual(this.showtimeReservationTimeHeader, uIRecommenderItem.showtimeReservationTimeHeader) && Intrinsics.areEqual(this.showtimeReservationTime, uIRecommenderItem.showtimeReservationTime) && this.progressBarProgress == uIRecommenderItem.progressBarProgress && Intrinsics.areEqual(this.pricePerGuest, uIRecommenderItem.pricePerGuest) && Intrinsics.areEqual(this.statusTextIcon, uIRecommenderItem.statusTextIcon) && Intrinsics.areEqual(this.statusDescription, uIRecommenderItem.statusDescription) && Intrinsics.areEqual(this.itemDescription, uIRecommenderItem.itemDescription) && Intrinsics.areEqual(this.primaryCTALabel, uIRecommenderItem.primaryCTALabel) && Intrinsics.areEqual(this.secondaryCTALabel, uIRecommenderItem.secondaryCTALabel) && Intrinsics.areEqual(this.activityType, uIRecommenderItem.activityType) && Intrinsics.areEqual(this.activityTypeIcon, uIRecommenderItem.activityTypeIcon) && Intrinsics.areEqual(this.bottomDescription, uIRecommenderItem.bottomDescription) && Intrinsics.areEqual(this.loadingMessage, uIRecommenderItem.loadingMessage) && Intrinsics.areEqual(this.itemType, uIRecommenderItem.itemType) && Intrinsics.areEqual(this.recommendedActivityType, uIRecommenderItem.recommendedActivityType) && Intrinsics.areEqual(this.recommenderRAActivityContent, uIRecommenderItem.recommenderRAActivityContent) && Intrinsics.areEqual(this.recommendedActivityParkId, uIRecommenderItem.recommendedActivityParkId) && Intrinsics.areEqual(this._guestList, uIRecommenderItem._guestList) && Intrinsics.areEqual(this.cardAccessibilityLabel, uIRecommenderItem.cardAccessibilityLabel) && Intrinsics.areEqual(this.cardAccessibilityHint, uIRecommenderItem.cardAccessibilityHint) && Intrinsics.areEqual(this.activityTypeAccessibilityLabel, uIRecommenderItem.activityTypeAccessibilityLabel) && Intrinsics.areEqual(this.planDetailsAccessibilityLabel, uIRecommenderItem.planDetailsAccessibilityLabel) && Intrinsics.areEqual(this.guestAvatarAccessibilityLabel, uIRecommenderItem.guestAvatarAccessibilityLabel) && Intrinsics.areEqual(this.guestAvatarAccessibilityHint, uIRecommenderItem.guestAvatarAccessibilityHint) && Intrinsics.areEqual(this.statuses, uIRecommenderItem.statuses) && Intrinsics.areEqual(this.footers, uIRecommenderItem.footers) && Intrinsics.areEqual(this.disclaimerPolicyAccessibilityLabel, uIRecommenderItem.disclaimerPolicyAccessibilityLabel) && Intrinsics.areEqual(this.ellipsesMenuButtonAccessibilityLabel, uIRecommenderItem.ellipsesMenuButtonAccessibilityLabel) && Intrinsics.areEqual(this.statusImageURL, uIRecommenderItem.statusImageURL) && Intrinsics.areEqual(this.analyticsTag, uIRecommenderItem.analyticsTag) && this.isExistingPlanItem == uIRecommenderItem.isExistingPlanItem && this.isRecommendedActivityItem == uIRecommenderItem.isRecommendedActivityItem && this.showRecommendationBackground == uIRecommenderItem.showRecommendationBackground && Intrinsics.areEqual(this.virtualQueueProgressContentId, uIRecommenderItem.virtualQueueProgressContentId) && this.virtualQueueProgressState == uIRecommenderItem.virtualQueueProgressState && Intrinsics.areEqual(this.detailsDeepLinkURL, uIRecommenderItem.detailsDeepLinkURL) && this.priorityLevel == uIRecommenderItem.priorityLevel && Intrinsics.areEqual(this.dashboardImageType, uIRecommenderItem.dashboardImageType) && Intrinsics.areEqual(this.dashboardImageUrl, uIRecommenderItem.dashboardImageUrl) && Intrinsics.areEqual(this._submenuTypes, uIRecommenderItem._submenuTypes) && Intrinsics.areEqual(getAnalyticsContext(), uIRecommenderItem.getAnalyticsContext()) && this.hideImage == uIRecommenderItem.hideImage && this.heightConsiderationsSelected == uIRecommenderItem.heightConsiderationsSelected && this.showAccessibilitySelected == uIRecommenderItem.showAccessibilitySelected && this._metaTier == uIRecommenderItem._metaTier && this.hasWhyThis == uIRecommenderItem.hasWhyThis && Intrinsics.areEqual(this.whyThisDescription, uIRecommenderItem.whyThisDescription) && this.isMustDo == uIRecommenderItem.isMustDo && Intrinsics.areEqual(this.hideParkPass, uIRecommenderItem.hideParkPass) && Intrinsics.areEqual(this.hideLocationHeader, uIRecommenderItem.hideLocationHeader) && Intrinsics.areEqual(this.hideParkName, uIRecommenderItem.hideParkName) && Intrinsics.areEqual(this.disableItemClick, uIRecommenderItem.disableItemClick) && this._viewType == uIRecommenderItem._viewType && Intrinsics.areEqual(this.thumbnail, uIRecommenderItem.thumbnail) && Intrinsics.areEqual(this.imageData, uIRecommenderItem.imageData) && Intrinsics.areEqual(this.bundleBannerContent, uIRecommenderItem.bundleBannerContent) && Intrinsics.areEqual(this.premierBannerUIContent, uIRecommenderItem.premierBannerUIContent);
    }

    @NotNull
    public final Builder generateBuilder() {
        return new Builder().activityType(this.activityType).activityTypeIcon(this.activityTypeIcon).analyticsContext(getAnalyticsContext()).avatarURL(this.avatarURL).cuisine(this.cuisine).dashboardImageType(this.dashboardImageType).dashboardImageUrl(this.dashboardImageUrl).detailsDeepLinkURL(this.detailsDeepLinkURL).endDate(this.endDate).facility(this.facility).facilityId(this.facilityId).statuses(this.statuses).footers(this.footers).bottomDescription(this.bottomDescription).guestList(getGuestList()).id(this.id).isExistingPlanItem(this.isExistingPlanItem).isRecommendedActivityItem(this.isRecommendedActivityItem).itineraryItem(this.itineraryItem).recommendedActivityType(this.recommendedActivityType).land(this.land).loadingMessage(this.loadingMessage).links(this.links).name(this.name).park(this.park).partySize(this.partySize).primaryCTA(this.primaryCTALabel, this.primaryDeepLink).priorityLevel(this.priorityLevel).recommendedArrivalHeader(this.recommendedArrivalHeader).recommendedArrivalTime(this.recommendedArrivalTime).showRecommendationBackground(this.showRecommendationBackground).showtimeReservationTime(this.showtimeReservationTime).showtimeReservationTimeHeader(this.showtimeReservationTimeHeader).startDate(this.startDate).statusImageURL(this.statusImageURL).submenuTypes(getSubmenuTypes()).viewingArea(this.viewingArea).viewType(get_viewType()).virtualQueueProgressStatus(this.virtualQueueProgressContentId, this.virtualQueueProgressState).waitTime(this.forecastedWaitTime).waitTimeHeader(this.forecastedWaitTimeHeader).hasWhyThis(this.hasWhyThis).whyThisDescription(this.whyThisDescription).isMustDo(this.isMustDo).sListItems(getSListItems()).viewType(this._viewType);
    }

    @Nullable
    public final String getActivityType() {
        return this.activityType;
    }

    @Nullable
    public final String getActivityTypeAccessibilityLabel() {
        return this.activityTypeAccessibilityLabel;
    }

    @Nullable
    public final String getActivityTypeIcon() {
        return this.activityTypeIcon;
    }

    @Nullable
    public Map<String, String> getAnalyticsContext() {
        return this.analyticsContext;
    }

    @Nullable
    public final String getAnalyticsTag() {
        return this.analyticsTag;
    }

    @Nullable
    public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> getAnalyticsTracker() {
        return this.analyticsTracker;
    }

    @Nullable
    public final String getAvatarURL() {
        return this.avatarURL;
    }

    @Nullable
    public final BottomDescription getBottomDescription() {
        return this.bottomDescription;
    }

    @NotNull
    public final Builder getBuilder() {
        return this.builder;
    }

    @Nullable
    public final RecommenderLLBundleContent getBundleBannerContent() {
        return this.bundleBannerContent;
    }

    @Nullable
    public final String getCardAccessibilityHint() {
        return this.cardAccessibilityHint;
    }

    @Nullable
    public final String getCardAccessibilityLabel() {
        return this.cardAccessibilityLabel;
    }

    @Nullable
    public final RecommenderTrackingContent getCardTrackingContent() {
        return this.cardTrackingContent;
    }

    public final int getCommitmentLevel() {
        return 7;
    }

    @Nullable
    public final String getCuisine() {
        return this.cuisine;
    }

    @Nullable
    public final String getDashboardImageType() {
        return this.dashboardImageType;
    }

    @Nullable
    public final String getDashboardImageUrl() {
        return this.dashboardImageUrl;
    }

    @Nullable
    public final String getDetailsDeepLinkURL() {
        return this.detailsDeepLinkURL;
    }

    @Nullable
    public final Boolean getDisableItemClick() {
        return this.disableItemClick;
    }

    @Nullable
    public final String getDisclaimerPolicyAccessibilityLabel() {
        return this.disclaimerPolicyAccessibilityLabel;
    }

    @Nullable
    public final String getEllipsesMenuButtonAccessibilityLabel() {
        return this.ellipsesMenuButtonAccessibilityLabel;
    }

    @Nullable
    public final Date getEndDate() {
        return this.endDate;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String getEndTimeHeader() {
        return this.endTimeHeader;
    }

    @Nullable
    public final String getEntityType() {
        String strSubstringAfter$default;
        String str = this.facilityId;
        if (str == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str, "entityType=", (String) null, 2, (Object) null)) == null) {
            return null;
        }
        return StringsKt.substringBefore$default(strSubstringAfter$default, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
    }

    @Nullable
    public final Facility getFacility() {
        return this.facility;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getFacilityName() {
        Facility facility = this.facility;
        if (facility != null) {
            return facility.getName();
        }
        return null;
    }

    @Nullable
    public final List<StatusInfo> getFooters() {
        return this.footers;
    }

    @Nullable
    public final String getForecastedWaitTime() {
        return this.forecastedWaitTime;
    }

    @Nullable
    public final String getForecastedWaitTimeHeader() {
        return this.forecastedWaitTimeHeader;
    }

    @Nullable
    public final String getGuestAvatarAccessibilityHint() {
        return this.guestAvatarAccessibilityHint;
    }

    @Nullable
    public final String getGuestAvatarAccessibilityLabel() {
        return this.guestAvatarAccessibilityLabel;
    }

    @Nullable
    public final List<Guest> getGuestList() {
        return this._guestList;
    }

    public final boolean getHasWhyThis() {
        return this.hasWhyThis;
    }

    public final boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    @Nullable
    public final Spannable getHelperHeader() {
        return this.helperHeader;
    }

    @Nullable
    public final String getHeroAnimationUrl() {
        Facility facility = this.facility;
        if (facility != null) {
            return facility.getDashboardHeroAnimationUrl();
        }
        return null;
    }

    public final boolean getHideImage() {
        return this.hideImage;
    }

    @Nullable
    public final Boolean getHideLocationHeader() {
        return this.hideLocationHeader;
    }

    @Nullable
    public final Boolean getHideParkName() {
        return this.hideParkName;
    }

    @Nullable
    public final Boolean getHideParkPass() {
        return this.hideParkPass;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Map<String, MediaFileData> getImageData() {
        return this.imageData;
    }

    @Nullable
    public final Spannable getItemDescription() {
        return this.itemDescription;
    }

    @Nullable
    public final Spannable getItemName() {
        return this.itemName;
    }

    @Nullable
    public final String getItemType() {
        return this.itemType;
    }

    @Nullable
    public final ItineraryItem getItineraryItem() {
        return this.itineraryItem;
    }

    @Nullable
    public final String getLand() {
        return this.land;
    }

    @Nullable
    public final Map<String, Link> getLinks() {
        return this.links;
    }

    @Nullable
    public final String getLoadingMessage() {
        return this.loadingMessage;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getPark() {
        return this.park;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @Nullable
    public final String getPlanDetailsAccessibilityLabel() {
        return this.planDetailsAccessibilityLabel;
    }

    @Nullable
    public final RecommenderPremierPassBannerContent getPremierBannerUIContent() {
        return this.premierBannerUIContent;
    }

    @Nullable
    public final String getPricePerGuest() {
        return this.pricePerGuest;
    }

    @Nullable
    public final Action getPrimaryCTAAction() {
        return this.primaryCTAAction;
    }

    @Nullable
    public final String getPrimaryCTALabel() {
        return this.primaryCTALabel;
    }

    @Nullable
    public final DeepLinkNavigationEntry getPrimaryDeepLink() {
        return this.primaryDeepLink;
    }

    public final int getPriorityLevel() {
        return this.priorityLevel;
    }

    public final int getProgressBarProgress() {
        return this.progressBarProgress;
    }

    @NotNull
    public final Function1<Action.DeepLink, Unit> getRAAction() {
        return this.rAAction;
    }

    @Nullable
    public final String getRecommendedActivityParkId() {
        return this.recommendedActivityParkId;
    }

    @Nullable
    public final String getRecommendedActivityType() {
        return this.recommendedActivityType;
    }

    @Nullable
    public final String getRecommendedArrivalHeader() {
        return this.recommendedArrivalHeader;
    }

    @Nullable
    public final String getRecommendedArrivalTime() {
        return this.recommendedArrivalTime;
    }

    @Nullable
    public final RecommenderRAContent getRecommenderRAActivityContent() {
        return this.recommenderRAActivityContent;
    }

    @Nullable
    public List<SList1.Builder> getSListItems() {
        return this.sListItems;
    }

    @Nullable
    public final String getSecondaryCTALabel() {
        return this.secondaryCTALabel;
    }

    @Nullable
    public final DeepLinkNavigationEntry getSecondaryDeepLink() {
        return this.secondaryDeepLink;
    }

    public final boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    public final boolean getShowRecommendationBackground() {
        return this.showRecommendationBackground;
    }

    @Nullable
    public final String getShowtimeReservationTime() {
        return this.showtimeReservationTime;
    }

    @Nullable
    public final String getShowtimeReservationTimeHeader() {
        return this.showtimeReservationTimeHeader;
    }

    @Nullable
    public final String getSquareAnimationUrl() {
        Facility facility = this.facility;
        if (facility != null) {
            return facility.getDashboardSquareAnimationUrl();
        }
        return null;
    }

    @Nullable
    public final Date getStartDate() {
        return this.startDate;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final String getStartTimeHeader() {
        return this.startTimeHeader;
    }

    @Nullable
    public final String getStatusDescription() {
        return this.statusDescription;
    }

    @Nullable
    public final String getStatusImageURL() {
        return this.statusImageURL;
    }

    @Nullable
    public final Spanned getStatusTextIcon() {
        return this.statusTextIcon;
    }

    @Nullable
    public final List<StatusInfo> getStatuses() {
        return this.statuses;
    }

    @Nullable
    public final List<SubMenuType> getSubmenuTypes() {
        return this._submenuTypes;
    }

    @Nullable
    public final MAAssetType getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    public final String getTrimmedName() {
        String str = Pattern.compile("–", 16).split(this.name)[0];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    /* JADX INFO: renamed from: getViewType, reason: from getter */
    public int get_viewType() {
        return this._viewType;
    }

    @Nullable
    public final String getViewingArea() {
        return this.viewingArea;
    }

    @Nullable
    public final String getVirtualQueueProgressContentId() {
        return this.virtualQueueProgressContentId;
    }

    public final int getVirtualQueueProgressState() {
        return this.virtualQueueProgressState;
    }

    @Nullable
    public final String getWhyThisDescription() {
        return this.whyThisDescription;
    }

    public final int get_metaTier() {
        return this._metaTier;
    }

    public final int get_viewType() {
        return this._viewType;
    }

    public final boolean isCancelLinkAvailable() {
        Map<String, Link> map = this.links;
        return (map == null || map.isEmpty() || this.links.get("cancel") == null) ? false : true;
    }

    /* JADX INFO: renamed from: isExistingPlanItem, reason: from getter */
    public final boolean getIsExistingPlanItem() {
        return this.isExistingPlanItem;
    }

    /* JADX INFO: renamed from: isMustDo, reason: from getter */
    public final boolean getIsMustDo() {
        return this.isMustDo;
    }

    /* JADX INFO: renamed from: isRecommendedActivityItem, reason: from getter */
    public final boolean getIsRecommendedActivityItem() {
        return this.isRecommendedActivityItem;
    }

    public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof UIRecommenderItem) && Intrinsics.areEqual(this.id, ((UIRecommenderItem) other).id);
    }

    public final int metaTier() {
        return this._metaTier;
    }

    public void setAnalyticsContext(@Nullable Map<String, String> map) {
        this.analyticsContext = map;
    }

    public final void setAnalyticsTag(@Nullable String str) {
        this.analyticsTag = str;
    }

    public final void setAnalyticsTracker(@Nullable Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function2) {
        this.analyticsTracker = function2;
    }

    public final void setAvatarURL(@Nullable String str) {
        this.avatarURL = str;
    }

    public final void setBottomDescription(@Nullable BottomDescription bottomDescription) {
        this.bottomDescription = bottomDescription;
    }

    public final void setCardAccessibilityHint(@Nullable String str) {
        this.cardAccessibilityHint = str;
    }

    public final void setCardAccessibilityLabel(@Nullable String str) {
        this.cardAccessibilityLabel = str;
    }

    public final void setCardTrackingContent(@Nullable RecommenderTrackingContent recommenderTrackingContent) {
        this.cardTrackingContent = recommenderTrackingContent;
    }

    public final void setDetailsDeepLinkURL(@Nullable String str) {
        this.detailsDeepLinkURL = str;
    }

    public final void setDisableItemClick(@Nullable Boolean bool) {
        this.disableItemClick = bool;
    }

    public final void setExistingPlanItem(boolean z) {
        this.isExistingPlanItem = z;
    }

    public final void setFooters(@Nullable List<StatusInfo> list) {
        this.footers = list;
    }

    public final void setHasWhyThis(boolean z) {
        this.hasWhyThis = z;
    }

    public final void setHeightConsiderationsSelected(boolean z) {
        this.heightConsiderationsSelected = z;
    }

    public final void setHideImage(boolean z) {
        this.hideImage = z;
    }

    public final void setHideLocationHeader(@Nullable Boolean bool) {
        this.hideLocationHeader = bool;
    }

    public final void setHideParkName(@Nullable Boolean bool) {
        this.hideParkName = bool;
    }

    public final void setHideParkPass(@Nullable Boolean bool) {
        this.hideParkPass = bool;
    }

    public final void setLoadingMessage(@Nullable String str) {
        this.loadingMessage = str;
    }

    public final void setMustDo(boolean z) {
        this.isMustDo = z;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPrimaryCTAAction(@Nullable Action action) {
        this.primaryCTAAction = action;
    }

    public final void setPrimaryCTALabel(@Nullable String str) {
        this.primaryCTALabel = str;
    }

    public final void setPrimaryDeepLink(@Nullable DeepLinkNavigationEntry deepLinkNavigationEntry) {
        this.primaryDeepLink = deepLinkNavigationEntry;
    }

    public final void setPriorityLevel(int i) {
        this.priorityLevel = i;
    }

    public final void setRAAction(@NotNull Function1<? super Action.DeepLink, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.rAAction = function1;
    }

    public final void setRecommendedActivityItem(boolean z) {
        this.isRecommendedActivityItem = z;
    }

    public final void setRecommendedActivityParkId(@Nullable String str) {
        this.recommendedActivityParkId = str;
    }

    public final void setRecommendedActivityType(@Nullable String str) {
        this.recommendedActivityType = str;
    }

    public final void setRecommendedArrivalTime(@Nullable String str) {
        this.recommendedArrivalTime = str;
    }

    public final void setRecommenderRAActivityContent(@Nullable RecommenderRAContent recommenderRAContent) {
        this.recommenderRAActivityContent = recommenderRAContent;
    }

    public void setSListItems(@Nullable List<SList1.Builder> list) {
        this.sListItems = list;
    }

    public final void setSecondaryDeepLink(@Nullable DeepLinkNavigationEntry deepLinkNavigationEntry) {
        this.secondaryDeepLink = deepLinkNavigationEntry;
    }

    public final void setShowAccessibilitySelected(boolean z) {
        this.showAccessibilitySelected = z;
    }

    public final void setShowRecommendationBackground(boolean z) {
        this.showRecommendationBackground = z;
    }

    public final void setStatusDescription(@Nullable String str) {
        this.statusDescription = str;
    }

    public final void setStatusTextIcon(@Nullable Spanned spanned) {
        this.statusTextIcon = spanned;
    }

    public final void setStatuses(@Nullable List<StatusInfo> list) {
        this.statuses = list;
    }

    public final void setVirtualQueueProgressContentId(@Nullable String str) {
        this.virtualQueueProgressContentId = str;
    }

    public final void setVirtualQueueProgressState(int i) {
        this.virtualQueueProgressState = i;
    }

    public final void setWhyThisDescription(@Nullable String str) {
        this.whyThisDescription = str;
    }

    public final void set_metaTier(int i) {
        this._metaTier = i;
    }

    public final void set_viewType(int i) {
        this._viewType = i;
    }

    public final void updateSubmenuTypes(@Nullable List<? extends SubMenuType> updatedSubmenus) {
        if (updatedSubmenus != null) {
            this._submenuTypes = updatedSubmenus;
        }
    }

    private UIRecommenderItem(Builder builder) {
        this.builder = builder;
        this.avatarURL = builder.getAvatarURL();
        this.name = builder.getName();
        this.itemName = builder.getItemName();
        this.helperHeader = builder.getHelperHeader();
        this.recommendedArrivalTime = builder.getRecommendedArrivalTime();
        this.statusTextIcon = builder.getStatusTextIcon();
        this.statusDescription = builder.getStatusDescription();
        this.itemDescription = builder.getItemDescription();
        this.primaryCTALabel = builder.getPrimaryCTALabel();
        this.recommendedActivityType = builder.getRecommendedActivityType();
        this.recommenderRAActivityContent = builder.getRecommenderRAActivityContent();
        this.recommendedActivityParkId = builder.getRecommendedActivityParkId();
        this.cardAccessibilityLabel = builder.getCardAccessibilityLabel();
        this.cardAccessibilityHint = builder.getCardAccessibilityHint();
        this.virtualQueueProgressState = -1;
        this.priorityLevel = PriorityOrderConstantsGenieCards.DEFAULT_ORDER_LEVEL;
        this._submenuTypes = builder.getSubmenuTypes();
        this._metaTier = MetaTierConstantsGenieCards.INSTANCE.getDEFAULT();
        this.whyThisDescription = builder.getWhyThisDescription();
        Boolean bool = Boolean.FALSE;
        this.hideParkName = bool;
        this.disableItemClick = bool;
        this._viewType = RecommenderConstants.RECOMMENDER_VIEW_TYPE;
        this.rAAction = new Function1() { // from class: n50.b
            public final Object invoke(Object obj) {
                return UIRecommenderItem.rAAction$lambda$0((Action.DeepLink) obj);
            }
        };
        this.id = builder.getId();
        this.facilityId = builder.getFacilityId();
        this.avatarURL = builder.getAvatarURL();
        this.name = builder.getName();
        this.park = builder.getPark();
        this.land = builder.getLand();
        this.startDate = builder.getStartDate();
        this.endDate = builder.getEndDate();
        this.partySize = builder.getPartySize();
        this.links = builder.getLinks();
        this.itineraryItem = builder.getItineraryItem();
        this.facility = builder.getFacility();
        this.showRecommendationBackground = builder.getShowRecommendationBackground();
        this.isExistingPlanItem = builder.getIsExistingPlanItem();
        this.isRecommendedActivityItem = builder.getIsRecommendedActivityItem();
        this.viewingArea = builder.getViewingArea();
        this.cuisine = builder.getCuisine();
        this.startTimeHeader = builder.getStartTimeHeader();
        this.startTime = builder.getStartTime();
        this.endTimeHeader = builder.getEndTimeHeader();
        this.endTime = builder.getEndTime();
        this.recommendedArrivalHeader = builder.getRecommendedArrivalHeader();
        this.recommendedArrivalTime = builder.getRecommendedArrivalTime();
        this.forecastedWaitTimeHeader = builder.getForecastedWaitTimeHeader();
        this.forecastedWaitTime = builder.getForecastedWaitTime();
        this.showtimeReservationTimeHeader = builder.getShowtimeReservationTimeHeader();
        this.showtimeReservationTime = builder.getShowtimeReservationTime();
        this.progressBarProgress = builder.getProgressBarProgress();
        this.pricePerGuest = builder.getPricePerGuest();
        this.statusDescription = builder.getStatusDescription();
        this.primaryCTALabel = builder.getPrimaryCTALabel();
        this.primaryCTAAction = builder.getPrimaryCTAAction();
        this.primaryDeepLink = builder.getPrimaryDeepLink();
        this.secondaryCTALabel = builder.getSecondaryCTALabel();
        this.secondaryDeepLink = builder.getSecondaryDeepLink();
        this.activityType = builder.getActivityType();
        this.activityTypeIcon = builder.getActivityTypeIcon();
        this.statuses = builder.getStatuses();
        this.footers = builder.getFooters();
        this.bottomDescription = builder.getBottomDescription();
        this.loadingMessage = builder.getLoadingMessage();
        this.itemType = builder.getItemType();
        this.recommendedActivityType = builder.getRecommendedActivityType();
        this._guestList = builder.getGuestList();
        this.cardAccessibilityLabel = builder.getCardAccessibilityLabel();
        this.cardAccessibilityHint = builder.getCardAccessibilityHint();
        this.activityTypeAccessibilityLabel = builder.getActivityTypeAccessibilityLabel();
        this.planDetailsAccessibilityLabel = builder.getPlanDetailsAccessibilityLabel();
        this.guestAvatarAccessibilityLabel = builder.getGuestAvatarAccessibilityLabel();
        this.guestAvatarAccessibilityHint = builder.getGuestAvatarAccessibilityHint();
        this.disclaimerPolicyAccessibilityLabel = builder.getDisclaimerPolicyAccessibilityLabel();
        this.ellipsesMenuButtonAccessibilityLabel = builder.getEllipsesMenuButtonAccessibilityLabel();
        this.virtualQueueProgressContentId = builder.getVirtualQueueProgressContentId();
        this.virtualQueueProgressState = builder.getVirtualQueueProgressState();
        this.statusImageURL = builder.getStatusImageURL();
        this.detailsDeepLinkURL = builder.getDetailsDeepLinkURL();
        this.dashboardImageType = builder.getDashboardImageType();
        this.dashboardImageUrl = builder.getDashboardImageUrl();
        this._submenuTypes = builder.getSubmenuTypes();
        setAnalyticsContext(builder.getAnalyticsContext());
        this.priorityLevel = builder.getPriorityLevel();
        this._metaTier = builder.getMetaTierLevel();
        this.hideImage = builder.getHideImage();
        this.heightConsiderationsSelected = builder.getHeightConsiderationsSelected();
        this.showAccessibilitySelected = builder.getShowAccessibilitySelected();
        this.hasWhyThis = builder.getHasWhyThis();
        this.whyThisDescription = builder.getWhyThisDescription();
        this.statusTextIcon = builder.getStatusTextIcon();
        this.isMustDo = builder.getIsMustDo();
        this.hideParkPass = builder.getHideParkPass();
        this.hideLocationHeader = builder.getHideLocationHeader();
        setSListItems(builder.getSListItems());
        this._viewType = builder.getViewTypeInt();
        this.thumbnail = builder.getThumbnail();
        this.rAAction = builder.getRAAction();
        this.analyticsTracker = builder.getAnalyticsTracker();
        this.cardTrackingContent = builder.getCardTrackingContent();
        this.imageData = builder.getImageData();
        this.bundleBannerContent = builder.getBundleBannerContent();
        this.premierBannerUIContent = builder.getPremierBannerUIContent();
    }
}
