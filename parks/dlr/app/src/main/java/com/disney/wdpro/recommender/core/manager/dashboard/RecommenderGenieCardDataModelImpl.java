package com.disney.wdpro.recommender.core.manager.dashboard;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryConflictTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryIndicatorData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryPlanTypeData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinFloatType;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.RecommenderIndicatorType;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.V3ItineraryItemConflict;
import com.disney.wdpro.recommender.services.model.V3ItineraryItemConflictType;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemAdapterTransformer;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemTransformer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\b<\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0003\b\u0082\u0001\b\u0007\u0018\u0000 \u0097\u00032\u00020\u0001:\u0002\u0097\u0003Bw\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010\"J\u0019\u0010)\u001a\u0004\u0018\u00010\b2\u0006\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u00020\b*\u00020\b2\u0006\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\b¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\b¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\u001d¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\b¢\u0006\u0004\b4\u00100R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010>\u001a\u0004\bP\u0010@R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010Q\u001a\u0004\bR\u0010SR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010T\u001a\u0004\bU\u0010VR$\u0010W\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010>\u001a\u0004\bX\u0010@\"\u0004\bY\u00100R$\u0010Z\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010>\u001a\u0004\b[\u0010@\"\u0004\b\\\u00100R$\u0010]\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b]\u0010>\u001a\u0004\b^\u0010@\"\u0004\b_\u00100R$\u0010`\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010>\u001a\u0004\ba\u0010@\"\u0004\bb\u00100R*\u0010e\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR*\u0010l\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010k8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bl\u0010f\u001a\u0004\bm\u0010h\"\u0004\bn\u0010jR*\u0010p\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bp\u0010f\u001a\u0004\bq\u0010h\"\u0004\br\u0010jR$\u0010s\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bs\u0010>\u001a\u0004\bt\u0010@\"\u0004\bu\u00100R$\u0010v\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bv\u0010>\u001a\u0004\bw\u0010@\"\u0004\bx\u00100R$\u0010y\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\by\u0010>\u001a\u0004\bz\u0010@\"\u0004\b{\u00100R$\u0010|\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b|\u0010>\u001a\u0004\b}\u0010@\"\u0004\b~\u00100R&\u0010\u007f\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010>\u001a\u0005\b\u0080\u0001\u0010@\"\u0005\b\u0081\u0001\u00100R(\u0010\u0082\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010>\u001a\u0005\b\u0083\u0001\u0010@\"\u0005\b\u0084\u0001\u00100R(\u0010\u0085\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010>\u001a\u0005\b\u0086\u0001\u0010@\"\u0005\b\u0087\u0001\u00100R(\u0010\u0088\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010>\u001a\u0005\b\u0089\u0001\u0010@\"\u0005\b\u008a\u0001\u00100R(\u0010\u008b\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010>\u001a\u0005\b\u008c\u0001\u0010@\"\u0005\b\u008d\u0001\u00100R&\u0010\u008e\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010>\u001a\u0005\b\u008f\u0001\u0010@\"\u0005\b\u0090\u0001\u00100R(\u0010\u0091\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010>\u001a\u0005\b\u0092\u0001\u0010@\"\u0005\b\u0093\u0001\u00100R(\u0010\u0094\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010>\u001a\u0005\b\u0095\u0001\u0010@\"\u0005\b\u0096\u0001\u00100R(\u0010\u0097\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010>\u001a\u0005\b\u0098\u0001\u0010@\"\u0005\b\u0099\u0001\u00100R(\u0010\u009a\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010>\u001a\u0005\b\u009b\u0001\u0010@\"\u0005\b\u009c\u0001\u00100R(\u0010\u009d\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010>\u001a\u0005\b\u009e\u0001\u0010@\"\u0005\b\u009f\u0001\u00100R.\u0010 \u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010c8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b \u0001\u0010f\u001a\u0005\b¡\u0001\u0010h\"\u0005\b¢\u0001\u0010jR(\u0010£\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010>\u001a\u0005\b¤\u0001\u0010@\"\u0005\b¥\u0001\u00100R(\u0010¦\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010>\u001a\u0005\b§\u0001\u0010@\"\u0005\b¨\u0001\u00100R(\u0010©\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010>\u001a\u0005\bª\u0001\u0010@\"\u0005\b«\u0001\u00100R(\u0010¬\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¬\u0001\u0010>\u001a\u0005\b\u00ad\u0001\u0010@\"\u0005\b®\u0001\u00100R(\u0010¯\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¯\u0001\u0010>\u001a\u0005\b°\u0001\u0010@\"\u0005\b±\u0001\u00100R,\u0010³\u0001\u001a\u0005\u0018\u00010²\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R,\u0010º\u0001\u001a\u0005\u0018\u00010¹\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R(\u0010À\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010>\u001a\u0005\bÁ\u0001\u0010@\"\u0005\bÂ\u0001\u00100R(\u0010Ã\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÃ\u0001\u0010>\u001a\u0005\bÄ\u0001\u0010@\"\u0005\bÅ\u0001\u00100R(\u0010Æ\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÆ\u0001\u0010>\u001a\u0005\bÇ\u0001\u0010@\"\u0005\bÈ\u0001\u00100R(\u0010É\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÉ\u0001\u0010>\u001a\u0005\bÊ\u0001\u0010@\"\u0005\bË\u0001\u00100R8\u0010Í\u0001\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010Ì\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R(\u0010Ó\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÓ\u0001\u0010>\u001a\u0005\bÔ\u0001\u0010@\"\u0005\bÕ\u0001\u00100R(\u0010Ö\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÖ\u0001\u0010>\u001a\u0005\b×\u0001\u0010@\"\u0005\bØ\u0001\u00100R(\u0010Ù\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÙ\u0001\u0010>\u001a\u0005\bÚ\u0001\u0010@\"\u0005\bÛ\u0001\u00100R(\u0010Ü\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÜ\u0001\u0010>\u001a\u0005\bÝ\u0001\u0010@\"\u0005\bÞ\u0001\u00100R8\u0010ß\u0001\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010Ì\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010Î\u0001\u001a\u0006\bà\u0001\u0010Ð\u0001\"\u0006\bá\u0001\u0010Ò\u0001R(\u0010â\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bâ\u0001\u0010>\u001a\u0005\bã\u0001\u0010@\"\u0005\bä\u0001\u00100R(\u0010å\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bå\u0001\u0010>\u001a\u0005\bæ\u0001\u0010@\"\u0005\bç\u0001\u00100R(\u0010è\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bè\u0001\u0010>\u001a\u0005\bé\u0001\u0010@\"\u0005\bê\u0001\u00100R(\u0010ë\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bë\u0001\u0010>\u001a\u0005\bì\u0001\u0010@\"\u0005\bí\u0001\u00100R8\u0010î\u0001\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010Ì\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010Î\u0001\u001a\u0006\bï\u0001\u0010Ð\u0001\"\u0006\bð\u0001\u0010Ò\u0001R(\u0010ñ\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bñ\u0001\u0010>\u001a\u0005\bò\u0001\u0010@\"\u0005\bó\u0001\u00100R(\u0010ô\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bô\u0001\u0010>\u001a\u0005\bõ\u0001\u0010@\"\u0005\bö\u0001\u00100R(\u0010÷\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b÷\u0001\u0010>\u001a\u0005\bø\u0001\u0010@\"\u0005\bù\u0001\u00100R(\u0010ú\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bú\u0001\u0010>\u001a\u0005\bû\u0001\u0010@\"\u0005\bü\u0001\u00100R(\u0010ý\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bý\u0001\u0010>\u001a\u0005\bþ\u0001\u0010@\"\u0005\bÿ\u0001\u00100R8\u0010\u0080\u0002\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010Ì\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0080\u0002\u0010Î\u0001\u001a\u0006\b\u0081\u0002\u0010Ð\u0001\"\u0006\b\u0082\u0002\u0010Ò\u0001R&\u0010\u0083\u0002\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0083\u0002\u0010>\u001a\u0005\b\u0084\u0002\u0010@\"\u0005\b\u0085\u0002\u00100R&\u0010\u0086\u0002\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0086\u0002\u0010>\u001a\u0005\b\u0087\u0002\u0010@\"\u0005\b\u0088\u0002\u00100R,\u0010\u008a\u0002\u001a\u0005\u0018\u00010\u0089\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R&\u0010\u0090\u0002\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0090\u0002\u0010>\u001a\u0005\b\u0091\u0002\u0010@\"\u0005\b\u0092\u0002\u00100R&\u0010\u0093\u0002\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0093\u0002\u0010>\u001a\u0005\b\u0094\u0002\u0010@\"\u0005\b\u0095\u0002\u00100R*\u0010\u0097\u0002\u001a\u00030\u0096\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0097\u0002\u0010\u0098\u0002\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002\"\u0006\b\u009b\u0002\u0010\u009c\u0002R(\u0010\u009d\u0002\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009d\u0002\u0010Q\u001a\u0005\b\u009e\u0002\u0010S\"\u0005\b\u009f\u0002\u0010\"R*\u0010 \u0002\u001a\u00030\u0089\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b \u0002\u0010¡\u0002\u001a\u0006\b¢\u0002\u0010£\u0002\"\u0006\b¤\u0002\u0010¥\u0002R\u0018\u0010§\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¦\u0002\u0010@R\u0018\u0010©\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¨\u0002\u0010@R\u0018\u0010«\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bª\u0002\u0010@R\u0018\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¬\u0002\u0010@R\u001e\u0010¯\u0002\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010k8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b®\u0002\u0010hR\u001e\u0010±\u0002\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010k8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0002\u0010hR\u001e\u0010³\u0002\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010c8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0002\u0010hR\u0018\u0010µ\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b´\u0002\u0010@R\u0018\u0010·\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0002\u0010@R\u0018\u0010¹\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¸\u0002\u0010@R\u0018\u0010»\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0002\u0010@R\u0018\u0010½\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¼\u0002\u0010@R\u0018\u0010¿\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¾\u0002\u0010@R\u0018\u0010Á\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0002\u0010@R\u0018\u0010Ã\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0002\u0010@R\u0018\u0010Å\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0002\u0010@R\u0016\u0010Ç\u0002\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0002\u0010@R\u0018\u0010É\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0002\u0010@R\u0018\u0010Ë\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0002\u0010@R\u0018\u0010Í\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0002\u0010@R\u0018\u0010Ï\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0002\u0010@R\u001e\u0010Ñ\u0002\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010k8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0002\u0010hR\u0018\u0010Ó\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÒ\u0002\u0010@R\u0018\u0010Õ\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0002\u0010@R\u0018\u0010×\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÖ\u0002\u0010@R\u0018\u0010Ù\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bØ\u0002\u0010@R\u0018\u0010Û\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0002\u0010@R\u001a\u0010Ý\u0002\u001a\u0005\u0018\u00010²\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÜ\u0002\u0010¶\u0001R\u001a\u0010ß\u0002\u001a\u0005\u0018\u00010¹\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÞ\u0002\u0010½\u0001R\u0018\u0010á\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bà\u0002\u0010@R\u0018\u0010ã\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bâ\u0002\u0010@R\u0018\u0010å\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bä\u0002\u0010@R\u0018\u0010ç\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bæ\u0002\u0010@R&\u0010é\u0002\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010Ì\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bè\u0002\u0010Ð\u0001R\u0018\u0010ë\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bê\u0002\u0010@R\u0018\u0010í\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bì\u0002\u0010@R\u0018\u0010ï\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bî\u0002\u0010@R\u0018\u0010ñ\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bð\u0002\u0010@R&\u0010ó\u0002\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010Ì\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bò\u0002\u0010Ð\u0001R\u0018\u0010õ\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bô\u0002\u0010@R\u0018\u0010÷\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bö\u0002\u0010@R\u0018\u0010ù\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bø\u0002\u0010@R\u0018\u0010û\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bú\u0002\u0010@R&\u0010ý\u0002\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010Ì\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bü\u0002\u0010Ð\u0001R\u0018\u0010ÿ\u0002\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bþ\u0002\u0010@R\u0018\u0010\u0081\u0003\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0003\u0010@R\u0018\u0010\u0083\u0003\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0003\u0010@R\u0018\u0010\u0085\u0003\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0003\u0010@R\u0018\u0010\u0087\u0003\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0003\u0010@R&\u0010\u0089\u0003\u001a\u0011\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010Ì\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0003\u0010Ð\u0001R\u0016\u0010\u008b\u0003\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0003\u0010@R\u0016\u0010\u008d\u0003\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0003\u0010@R\u001a\u0010\u008f\u0003\u001a\u0005\u0018\u00010\u0089\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008e\u0003\u0010\u008d\u0002R\u0016\u0010\u0091\u0003\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0003\u0010@R\u0016\u0010\u0093\u0003\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0003\u0010@R\u0018\u0010\u0095\u0003\u001a\u00030\u0096\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0094\u0003\u0010\u009a\u0002R\u0017\u0010 \u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0003\u0010S¨\u0006\u0098\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryItem", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "", "drawableFolder", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer;", "transformer", "facilityId", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommendedActivityItem", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "dashboardTypeData", "<init>", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Landroid/content/Context;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/manager/FacilityManager;Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;)V", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "statusInfo", "", "determineFooterAccessibility", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;)V", "uiRecommenderItem", "generateDataModelFromRecommendedActivity", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "recommendedActivityData", "getDeepLinkUrl", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;)Ljava/lang/String;", "generateDataModelFromUIRecommenderItem", RecommenderConstants.ID, "getParkNameFromId", "(Ljava/lang/String;)Ljava/lang/String;", "replace", "splitAndReplaceText", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "value", "updateSectionTitle", "(Ljava/lang/String;)V", "addSectionFooter", "generatePlanAccessibility", "()V", "updatePlanAccessibility", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "getItineraryItem", "()Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Ljava/lang/String;", "getDrawableFolder", "()Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer;", "getTransformer", "()Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer;", "getFacilityId", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getRecommendedActivityItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "getDashboardTypeData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "_header", "get_header$recommender_lib_release", "set_header$recommender_lib_release", "_headerIcon", "get_headerIcon$recommender_lib_release", "set_headerIcon$recommender_lib_release", "_title", "get_title$recommender_lib_release", "set_title$recommender_lib_release", "_subtitle", "get_subtitle$recommender_lib_release", "set_subtitle$recommender_lib_release", "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieDashboardCellCardItemDescription;", "_description", "Ljava/util/List;", "get_description$recommender_lib_release", "()Ljava/util/List;", "set_description$recommender_lib_release", "(Ljava/util/List;)V", "", "_rABullets", "get_rABullets$recommender_lib_release", "set_rABullets$recommender_lib_release", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieFooterDataModel;", "_footers", "get_footers$recommender_lib_release", "set_footers$recommender_lib_release", "_footerDescription", "get_footerDescription$recommender_lib_release", "set_footerDescription$recommender_lib_release", "_footerDescriptionIcon", "get_footerDescriptionIcon$recommender_lib_release", "set_footerDescriptionIcon$recommender_lib_release", "_sectionTitle", "get_sectionTitle$recommender_lib_release", "set_sectionTitle$recommender_lib_release", "_sectionTitleAccessibility", "get_sectionTitleAccessibility$recommender_lib_release", "set_sectionTitleAccessibility$recommender_lib_release", "_sectionFooterText", "get_sectionFooterText$recommender_lib_release", "set_sectionFooterText$recommender_lib_release", "_sectionFooterIcon", "get_sectionFooterIcon$recommender_lib_release", "set_sectionFooterIcon$recommender_lib_release", "_sectionFooterIconColor", "get_sectionFooterIconColor$recommender_lib_release", "set_sectionFooterIconColor$recommender_lib_release", "_sectionFooterIconBackgroundColor", "get_sectionFooterIconBackgroundColor$recommender_lib_release", "set_sectionFooterIconBackgroundColor$recommender_lib_release", "_sectionFooterAccessibility", "get_sectionFooterAccessibility$recommender_lib_release", "set_sectionFooterAccessibility$recommender_lib_release", "_planAccessibility", "get_planAccessibility$recommender_lib_release", "set_planAccessibility$recommender_lib_release", "_backgroundColor", "get_backgroundColor$recommender_lib_release", "set_backgroundColor$recommender_lib_release", "_backgroundImageUrl", "get_backgroundImageUrl$recommender_lib_release", "set_backgroundImageUrl$recommender_lib_release", "_backgroundImageType", "get_backgroundImageType$recommender_lib_release", "set_backgroundImageType$recommender_lib_release", "_backgroundGradientStart", "get_backgroundGradientStart$recommender_lib_release", "set_backgroundGradientStart$recommender_lib_release", "_backgroundGradientEnd", "get_backgroundGradientEnd$recommender_lib_release", "set_backgroundGradientEnd$recommender_lib_release", "_barGradientColors", "get_barGradientColors$recommender_lib_release", "set_barGradientColors$recommender_lib_release", "_thumbnailUrl", "get_thumbnailUrl$recommender_lib_release", "set_thumbnailUrl$recommender_lib_release", "_thumbnailType", "get_thumbnailType$recommender_lib_release", "set_thumbnailType$recommender_lib_release", "_bigMediaUrl", "get_bigMediaUrl$recommender_lib_release", "set_bigMediaUrl$recommender_lib_release", "_bigMediaUrlAccessibility", "get_bigMediaUrlAccessibility$recommender_lib_release", "set_bigMediaUrlAccessibility$recommender_lib_release", "_bigMediaType", "get_bigMediaType$recommender_lib_release", "set_bigMediaType$recommender_lib_release", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieBigMediaPosition;", "_bigMediaPosition", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieBigMediaPosition;", "get_bigMediaPosition$recommender_lib_release", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieBigMediaPosition;", "set_bigMediaPosition$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieBigMediaPosition;)V", "", "_bigMediaRatio", "Ljava/lang/Float;", "get_bigMediaRatio$recommender_lib_release", "()Ljava/lang/Float;", "set_bigMediaRatio$recommender_lib_release", "(Ljava/lang/Float;)V", "_footerDescriptionIconBackgroundColor", "get_footerDescriptionIconBackgroundColor$recommender_lib_release", "set_footerDescriptionIconBackgroundColor$recommender_lib_release", "_footerDescriptionIconColor", "get_footerDescriptionIconColor$recommender_lib_release", "set_footerDescriptionIconColor$recommender_lib_release", "_moduleDeeplink", "get_moduleDeeplink$recommender_lib_release", "set_moduleDeeplink$recommender_lib_release", "_moduleDeeplinkAnalyticsAction", "get_moduleDeeplinkAnalyticsAction$recommender_lib_release", "set_moduleDeeplinkAnalyticsAction$recommender_lib_release", "", "_moduleDeeplinkAnalyticsData", "Ljava/util/Map;", "get_moduleDeeplinkAnalyticsData$recommender_lib_release", "()Ljava/util/Map;", "set_moduleDeeplinkAnalyticsData$recommender_lib_release", "(Ljava/util/Map;)V", "_primaryCTATitle", "get_primaryCTATitle$recommender_lib_release", "set_primaryCTATitle$recommender_lib_release", "_primaryCTADeeplink", "get_primaryCTADeeplink$recommender_lib_release", "set_primaryCTADeeplink$recommender_lib_release", "_primaryCTAAccessibility", "get_primaryCTAAccessibility$recommender_lib_release", "set_primaryCTAAccessibility$recommender_lib_release", "_primaryCTAAnalyticsAction", "get_primaryCTAAnalyticsAction$recommender_lib_release", "set_primaryCTAAnalyticsAction$recommender_lib_release", "_primaryCTAAnalyticsData", "get_primaryCTAAnalyticsData$recommender_lib_release", "set_primaryCTAAnalyticsData$recommender_lib_release", "_secondaryCTATitle", "get_secondaryCTATitle$recommender_lib_release", "set_secondaryCTATitle$recommender_lib_release", "_secondaryCTADeeplink", "get_secondaryCTADeeplink$recommender_lib_release", "set_secondaryCTADeeplink$recommender_lib_release", "_secondaryCTAAccessibility", "get_secondaryCTAAccessibility$recommender_lib_release", "set_secondaryCTAAccessibility$recommender_lib_release", "_secondaryCTAAnalyticsAction", "get_secondaryCTAAnalyticsAction$recommender_lib_release", "set_secondaryCTAAnalyticsAction$recommender_lib_release", "_secondaryCTAAnalyticsData", "get_secondaryCTAAnalyticsData$recommender_lib_release", "set_secondaryCTAAnalyticsData$recommender_lib_release", "_footerCTABackgroundColor", "get_footerCTABackgroundColor$recommender_lib_release", "set_footerCTABackgroundColor$recommender_lib_release", "_footerCTATitle", "get_footerCTATitle$recommender_lib_release", "set_footerCTATitle$recommender_lib_release", "_footerCTADeeplink", "get_footerCTADeeplink$recommender_lib_release", "set_footerCTADeeplink$recommender_lib_release", "_footerCTAAccessibility", "get_footerCTAAccessibility$recommender_lib_release", "set_footerCTAAccessibility$recommender_lib_release", "_footerCTAAnalyticsAction", "get_footerCTAAnalyticsAction$recommender_lib_release", "set_footerCTAAnalyticsAction$recommender_lib_release", "_footerCTAAnalyticsData", "get_footerCTAAnalyticsData$recommender_lib_release", "set_footerCTAAnalyticsData$recommender_lib_release", "_cardId", "get_cardId$recommender_lib_release", "set_cardId$recommender_lib_release", "_minAppVersion", "get_minAppVersion$recommender_lib_release", "set_minAppVersion$recommender_lib_release", "", "_darkMode", "Ljava/lang/Boolean;", "get_darkMode$recommender_lib_release", "()Ljava/lang/Boolean;", "set_darkMode$recommender_lib_release", "(Ljava/lang/Boolean;)V", "_analyticsListValue", "get_analyticsListValue$recommender_lib_release", "set_analyticsListValue$recommender_lib_release", "_dynamicModuleId", "get_dynamicModuleId$recommender_lib_release", "set_dynamicModuleId$recommender_lib_release", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieCardType;", "_cardType", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieCardType;", "get_cardType$recommender_lib_release", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieCardType;", "set_cardType$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieCardType;)V", "_uiRecommenderItem", "get_uiRecommenderItem$recommender_lib_release", "set_uiRecommenderItem$recommender_lib_release", "_isOnboardingCard", "Z", "get_isOnboardingCard$recommender_lib_release", "()Z", "set_isOnboardingCard$recommender_lib_release", "(Z)V", "getHeader", "header", "getHeaderIcon", "headerIcon", "getTitle", "title", "getSubtitle", "subtitle", "getDescription", RecommenderThemerConstants.DESCRIPTION, "getRABullets", "rABullets", "getFooters", "footers", "getFooterDescription", "footerDescription", "getFooterDescriptionIcon", "footerDescriptionIcon", "getSectionTitle", "sectionTitle", "getSectionTitleAccessibility", "sectionTitleAccessibility", "getSectionFooterText", "sectionFooterText", "getSectionFooterIcon", "sectionFooterIcon", "getSectionFooterIconColor", "sectionFooterIconColor", "getSectionFooterIconBackgroundColor", "sectionFooterIconBackgroundColor", "getSectionFooterAccessibility", "sectionFooterAccessibility", "getPlanAccessibility", "planAccessibility", "getBackgroundImageUrl", "backgroundImageUrl", "getBackgroundImageType", "backgroundImageType", "getBackgroundGradientStart", "backgroundGradientStart", "getBackgroundGradientEnd", "backgroundGradientEnd", "getBarGradientColors", "barGradientColors", "getThumbnailUrl", "thumbnailUrl", "getThumbnailType", "thumbnailType", "getBigMediaUrl", "bigMediaUrl", "getBigMediaUrlAccessibility", "bigMediaUrlAccessibility", "getBigMediaType", "bigMediaType", "getBigMediaPosition", "bigMediaPosition", "getBigMediaRatio", "bigMediaRatio", "getFooterDescriptionIconBackgroundColor", "footerDescriptionIconBackgroundColor", "getFooterDescriptionIconColor", "footerDescriptionIconColor", "getModuleDeepLink", "moduleDeepLink", "getModuleDeeplinkAnalyticsAction", "moduleDeeplinkAnalyticsAction", "getModuleDeeplinkAnalyticsData", "moduleDeeplinkAnalyticsData", "getPrimaryCTATitle", "primaryCTATitle", "getPrimaryCTADeeplink", "primaryCTADeeplink", "getPrimaryCTAAccessibility", "primaryCTAAccessibility", "getPrimaryCTAAnalyticsAction", "primaryCTAAnalyticsAction", "getPrimaryCTAAnalyticsData", "primaryCTAAnalyticsData", "getSecondaryCTATitle", "secondaryCTATitle", "getSecondaryCTADeeplink", "secondaryCTADeeplink", "getSecondaryCTAAccessibility", "secondaryCTAAccessibility", "getSecondaryCTAAnalyticsAction", "secondaryCTAAnalyticsAction", "getSecondaryCTAAnalyticsData", "secondaryCTAAnalyticsData", "getFooterCTABackgroundColor", "footerCTABackgroundColor", "getFooterCTATitle", "footerCTATitle", "getFooterCTADeeplink", "footerCTADeeplink", "getFooterCTAAccessibility", "footerCTAAccessibility", "getFooterCTAAnalyticsAction", "footerCTAAnalyticsAction", "getFooterCTAAnalyticsData", "footerCTAAnalyticsData", "getCardId", "cardId", "getMinAppVersion", "minAppVersion", "getDarkMode", "darkMode", "getAnalyticsListValue", "analyticsListValue", "getDynamicModuleId", "dynamicModuleId", "getCardType", "cardType", "getUiRecommenderItem", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGenieCardDataModelImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieCardDataModelImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,548:1\n1878#2,3:549\n1617#2,9:554\n1869#2:563\n1870#2:565\n1626#2:566\n1869#2,2:568\n13805#3,2:552\n1#4:564\n1#4:567\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieCardDataModelImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl\n*L\n255#1:549,3\n385#1:554,9\n385#1:563\n385#1:565\n385#1:566\n461#1:568,2\n271#1:552,2\n385#1:564\n*E\n"})
public final class RecommenderGenieCardDataModelImpl implements RecommenderGenieCardDataModel {

    @NotNull
    private static final String COMMA_SEPARATOR = ",";

    @NotNull
    private static final String TEXT_SEARCH_STRING = "text";

    @NotNull
    private String _analyticsListValue;

    @Nullable
    private String _backgroundColor;

    @Nullable
    private String _backgroundGradientEnd;

    @Nullable
    private String _backgroundGradientStart;

    @Nullable
    private String _backgroundImageType;

    @Nullable
    private String _backgroundImageUrl;

    @Nullable
    private List<String> _barGradientColors;

    @Nullable
    private GenieBigMediaPosition _bigMediaPosition;

    @Nullable
    private Float _bigMediaRatio;

    @Nullable
    private String _bigMediaType;

    @Nullable
    private String _bigMediaUrl;

    @Nullable
    private String _bigMediaUrlAccessibility;

    @NotNull
    private String _cardId;

    @NotNull
    private GenieCardType _cardType;

    @Nullable
    private Boolean _darkMode;

    @Nullable
    private List<GenieDashboardCellCardItemDescription> _description;

    @NotNull
    private String _dynamicModuleId;

    @Nullable
    private String _footerCTAAccessibility;

    @Nullable
    private String _footerCTAAnalyticsAction;

    @Nullable
    private Map<String, String> _footerCTAAnalyticsData;

    @Nullable
    private String _footerCTABackgroundColor;

    @Nullable
    private String _footerCTADeeplink;

    @Nullable
    private String _footerCTATitle;

    @Nullable
    private String _footerDescription;

    @Nullable
    private String _footerDescriptionIcon;

    @Nullable
    private String _footerDescriptionIconBackgroundColor;

    @Nullable
    private String _footerDescriptionIconColor;

    @Nullable
    private List<RecommenderGenieFooterDataModel> _footers;

    @Nullable
    private String _header;

    @Nullable
    private String _headerIcon;
    private boolean _isOnboardingCard;

    @NotNull
    private String _minAppVersion;

    @Nullable
    private String _moduleDeeplink;

    @Nullable
    private String _moduleDeeplinkAnalyticsAction;

    @Nullable
    private Map<String, String> _moduleDeeplinkAnalyticsData;

    @NotNull
    private String _planAccessibility;

    @Nullable
    private String _primaryCTAAccessibility;

    @Nullable
    private String _primaryCTAAnalyticsAction;

    @Nullable
    private Map<String, String> _primaryCTAAnalyticsData;

    @Nullable
    private String _primaryCTADeeplink;

    @Nullable
    private String _primaryCTATitle;

    @Nullable
    private List<String> _rABullets;

    @Nullable
    private String _secondaryCTAAccessibility;

    @Nullable
    private String _secondaryCTAAnalyticsAction;

    @Nullable
    private Map<String, String> _secondaryCTAAnalyticsData;

    @Nullable
    private String _secondaryCTADeeplink;

    @Nullable
    private String _secondaryCTATitle;

    @Nullable
    private String _sectionFooterAccessibility;

    @Nullable
    private String _sectionFooterIcon;

    @Nullable
    private String _sectionFooterIconBackgroundColor;

    @Nullable
    private String _sectionFooterIconColor;

    @Nullable
    private String _sectionFooterText;

    @Nullable
    private String _sectionTitle;

    @Nullable
    private String _sectionTitleAccessibility;

    @Nullable
    private String _subtitle;

    @Nullable
    private String _thumbnailType;

    @Nullable
    private String _thumbnailUrl;

    @Nullable
    private String _title;

    @Nullable
    private UIRecommenderItem _uiRecommenderItem;

    @NotNull
    private final Context context;

    @Nullable
    private final DashboardTypeData dashboardTypeData;

    @NotNull
    private final IDateTimeUtils dateTimeUtils;

    @NotNull
    private final String drawableFolder;

    @Nullable
    private final String facilityId;

    @NotNull
    private final FacilityManager facilityManager;

    @Nullable
    private final ItineraryItem itineraryItem;

    @NotNull
    private final PicassoUtils picassoUtils;

    @Nullable
    private final UIRecommenderItem recommendedActivityItem;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Nullable
    private final ItineraryItemAdapterTransformer transformer;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderIndicatorType.values().length];
            try {
                iArr[RecommenderIndicatorType.ACCESSIBILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderIndicatorType.TIPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderIndicatorType.NOT_AVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RecommenderGenieCardDataModelImpl(@Nullable ItineraryItem itineraryItem, @NotNull Context context, @NotNull RecommenderThemer recommenderThemer, @NotNull String str, @NotNull FacilityManager facilityManager, @NotNull PicassoUtils picassoUtils, @NotNull x xVar, @NotNull IDateTimeUtils iDateTimeUtils, @Nullable ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, @Nullable String str2, @Nullable UIRecommenderItem uIRecommenderItem, @Nullable DashboardTypeData dashboardTypeData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(str, "drawableFolder");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(iDateTimeUtils, "dateTimeUtils");
        this.itineraryItem = itineraryItem;
        this.context = context;
        this.recommenderThemer = recommenderThemer;
        this.drawableFolder = str;
        this.facilityManager = facilityManager;
        this.picassoUtils = picassoUtils;
        this.time = xVar;
        this.dateTimeUtils = iDateTimeUtils;
        this.transformer = itineraryItemAdapterTransformer;
        this.facilityId = str2;
        this.recommendedActivityItem = uIRecommenderItem;
        this.dashboardTypeData = dashboardTypeData;
        this._planAccessibility = "";
        this._bigMediaPosition = GenieBigMediaPosition.bottom;
        this._cardId = "";
        this._minAppVersion = "";
        this._analyticsListValue = "";
        this._dynamicModuleId = "";
        this._cardType = GenieCardType.onboarding;
        if (itineraryItem != null && itineraryItemAdapterTransformer != null) {
            UIRecommenderItem uIRecommenderItemTransform$default = ItineraryItemTransformer.transform$default(itineraryItemAdapterTransformer, itineraryItem, true, Intrinsics.areEqual(dashboardTypeData != null ? dashboardTypeData.getId() : null, RecommenderConstants.DASHBOARD_NEXT_PLANS_FUTURE_PLANS), (List) null, 8, (Object) null);
            if (uIRecommenderItemTransform$default != null) {
                generateDataModelFromUIRecommenderItem(uIRecommenderItemTransform$default);
            }
        }
        if (uIRecommenderItem != null) {
            generateDataModelFromRecommendedActivity(uIRecommenderItem);
        }
    }

    private final void determineFooterAccessibility(UIRecommenderItem.StatusInfo statusInfo) {
        for (RecommenderIndicatorType recommenderIndicatorType : RecommenderIndicatorType.values()) {
            ItineraryIndicatorData itineraryIndicator = this.recommenderThemer.getItineraryIndicator(recommenderIndicatorType);
            if (Intrinsics.areEqual(statusInfo.getIcon(), itineraryIndicator != null ? itineraryIndicator.getIcon() : null)) {
                int i = WhenMappings.$EnumSwitchMapping$0[recommenderIndicatorType.ordinal()];
                if (i == 1) {
                    this._footerCTAAccessibility = this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityAccessibility, MapsKt.mapOf(TuplesKt.to("text", this._footerDescription + RecommenderConstants.SPACE + this._footerCTATitle)));
                } else if (i == 2) {
                    this._footerCTAAccessibility = this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityTip, MapsKt.mapOf(TuplesKt.to("text", this._footerDescription + RecommenderConstants.SPACE + this._footerCTATitle)));
                } else if (i != 3) {
                    this._footerCTAAccessibility = this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", this._footerDescription + RecommenderConstants.SPACE + this._footerCTATitle)));
                } else {
                    this._footerCTAAccessibility = this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityAlert, MapsKt.mapOf(TuplesKt.to("text", this._footerDescription + RecommenderConstants.SPACE + this._footerCTATitle)));
                }
            }
        }
    }

    private final void generateDataModelFromRecommendedActivity(UIRecommenderItem uiRecommenderItem) {
        RecommenderRAContent recommenderRAActivityContent = uiRecommenderItem.getRecommenderRAActivityContent();
        if (recommenderRAActivityContent == null) {
            return;
        }
        ItineraryItem itineraryItem = uiRecommenderItem.getItineraryItem();
        if (itineraryItem == null || !itineraryItem.isExistingPlanItem()) {
            this._cardType = GenieCardType.rightAligned;
            this._barGradientColors = RecommenderDelegateAdapter.CardViewUtil.INSTANCE.getLeftSideGradients(this.context);
        } else {
            this._cardType = GenieCardType.fullWidth;
            this._barGradientColors = null;
        }
        this._title = recommenderRAActivityContent.getTitle();
        RecommenderRAContent.HeaderContent headerContent = recommenderRAActivityContent.getHeaderContent();
        this._headerIcon = headerContent.getHeaderIcon();
        this._header = headerContent.getHeaderText();
        this._thumbnailUrl = this.recommenderThemer.getImageUrl(recommenderRAActivityContent.getDashboardImageUrl());
        this._thumbnailType = "STATIC";
        if (this._description == null) {
            this._description = new ArrayList();
        }
        List<GenieDashboardCellCardItemDescription> list = this._description;
        if (list != null) {
            list.add(new GenieDashboardCellCardItemDescription(recommenderRAActivityContent.getDescription(), null, recommenderRAActivityContent.getDescription()));
        }
        this._rABullets = CollectionsKt.toList(recommenderRAActivityContent.getRaBullets().values());
        this._primaryCTATitle = recommenderRAActivityContent.getCtaTitle();
        this._primaryCTAAnalyticsData = uiRecommenderItem.getAnalyticsContext();
        String deepLinkUrl = getDeepLinkUrl(uiRecommenderItem, recommenderRAActivityContent);
        this._moduleDeeplink = deepLinkUrl;
        this._moduleDeeplinkAnalyticsData = uiRecommenderItem.getAnalyticsContext();
        this._primaryCTADeeplink = deepLinkUrl;
        this._primaryCTAAccessibility = splitAndReplaceText(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton), String.valueOf(this._primaryCTATitle));
        this._uiRecommenderItem = uiRecommenderItem;
        generatePlanAccessibility();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:146:0x021e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0221  */
    /* JADX WARN: Code duplicated, block: B:160:0x024e  */
    /* JADX WARN: Code duplicated, block: B:163:0x025f A[LOOP:1: B:161:0x0259->B:163:0x025f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:179:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:183:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:188:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:191:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:194:0x0312  */
    /* JADX WARN: Code duplicated, block: B:196:0x031a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0321  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x010c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x0135  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:89:0x016d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0170  */
    /* JADX WARN: Code duplicated, block: B:97:0x017f  */
    private final void generateDataModelFromUIRecommenderItem(UIRecommenderItem uiRecommenderItem) {
        String park;
        boolean z;
        String startTimeHeader;
        boolean z2;
        String endTimeHeader;
        boolean z3;
        String recommendedArrivalHeader;
        boolean z4;
        String showtimeReservationTimeHeader;
        boolean z5;
        String forecastedWaitTimeHeader;
        boolean z6;
        List<UIRecommenderItem.StatusInfo> footers;
        List<UIRecommenderItem.StatusInfo> footers2;
        String statusDescription;
        String statusImageURL;
        String secondaryCTALabel;
        DeepLinkNavigationEntry secondaryDeepLink;
        Uri uri;
        UIRecommenderItem.StatusInfo statusInfo;
        DeepLinkNavigationEntry deepLink;
        ItineraryItem itineraryItem;
        String conflictType;
        ItineraryConflictTypeData itineraryConflictType;
        String conflictType2;
        V3ItineraryItemConflict conflict;
        ArrayList arrayList;
        Iterator<T> it;
        String forecastedWaitTime;
        List<GenieDashboardCellCardItemDescription> list;
        String showtimeReservationTime;
        boolean z7;
        List<GenieDashboardCellCardItemDescription> list2;
        String recommendedArrivalTime;
        boolean z8;
        List<GenieDashboardCellCardItemDescription> list3;
        String endTime;
        boolean z9;
        List<GenieDashboardCellCardItemDescription> list4;
        String startTime;
        boolean z10;
        List<GenieDashboardCellCardItemDescription> list5;
        List<GenieDashboardCellCardItemDescription> list6;
        List listEmptyList;
        String strConvertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy;
        String description;
        List parks;
        ItineraryItem itineraryItem2 = uiRecommenderItem.getItineraryItem();
        boolean z11 = true;
        if (itineraryItem2 == null || !itineraryItem2.isExistingPlanItem()) {
            this._cardType = GenieCardType.rightAligned;
            this._barGradientColors = RecommenderDelegateAdapter.CardViewUtil.INSTANCE.getLeftSideGradients(this.context);
        } else {
            this._cardType = GenieCardType.fullWidth;
            this._barGradientColors = null;
        }
        if (this._description == null) {
            this._description = new ArrayList();
        }
        ItineraryItem itineraryItem3 = uiRecommenderItem.getItineraryItem();
        if ((itineraryItem3 != null ? itineraryItem3.getParks() : null) == null) {
            this._title = URLDecoder.decode(uiRecommenderItem.getName(), "UTF-8");
            park = uiRecommenderItem.getPark();
            if (park != null || StringsKt.isBlank(park)) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (list6 = this._description) != null) {
                list6.add(new GenieDashboardCellCardItemDescription(null, uiRecommenderItem.getPark(), uiRecommenderItem.getPark()));
            }
            startTimeHeader = uiRecommenderItem.getStartTimeHeader();
            if (startTimeHeader != null || StringsKt.isBlank(startTimeHeader)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                startTime = uiRecommenderItem.getStartTime();
                if (startTime != null || StringsKt.isBlank(startTime)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && (list5 = this._description) != null) {
                    list5.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getStartTimeHeader(), uiRecommenderItem.getStartTime(), null, 4, null));
                }
            }
            endTimeHeader = uiRecommenderItem.getEndTimeHeader();
            if (endTimeHeader != null || StringsKt.isBlank(endTimeHeader)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                endTime = uiRecommenderItem.getEndTime();
                if (endTime != null || StringsKt.isBlank(endTime)) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9 && (list4 = this._description) != null) {
                    list4.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getEndTimeHeader(), uiRecommenderItem.getEndTime(), null, 4, null));
                }
            }
            recommendedArrivalHeader = uiRecommenderItem.getRecommendedArrivalHeader();
            if (recommendedArrivalHeader != null || StringsKt.isBlank(recommendedArrivalHeader)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4) {
                recommendedArrivalTime = uiRecommenderItem.getRecommendedArrivalTime();
                if (recommendedArrivalTime != null || StringsKt.isBlank(recommendedArrivalTime)) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (!z8 && (list3 = this._description) != null) {
                    list3.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getRecommendedArrivalHeader(), uiRecommenderItem.getRecommendedArrivalTime(), null, 4, null));
                }
            }
            showtimeReservationTimeHeader = uiRecommenderItem.getShowtimeReservationTimeHeader();
            if (showtimeReservationTimeHeader != null || StringsKt.isBlank(showtimeReservationTimeHeader)) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                showtimeReservationTime = uiRecommenderItem.getShowtimeReservationTime();
                if (showtimeReservationTime != null || StringsKt.isBlank(showtimeReservationTime)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (!z7 && (list2 = this._description) != null) {
                    list2.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getShowtimeReservationTimeHeader(), uiRecommenderItem.getShowtimeReservationTime(), null, 4, null));
                }
            }
            forecastedWaitTimeHeader = uiRecommenderItem.getForecastedWaitTimeHeader();
            if (forecastedWaitTimeHeader != null || StringsKt.isBlank(forecastedWaitTimeHeader)) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                forecastedWaitTime = uiRecommenderItem.getForecastedWaitTime();
                if (forecastedWaitTime != null && !StringsKt.isBlank(forecastedWaitTime)) {
                    z11 = false;
                }
                if (!z11 && (list = this._description) != null) {
                    list.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getForecastedWaitTimeHeader(), uiRecommenderItem.getForecastedWaitTime(), null, 4, null));
                }
            }
            footers = uiRecommenderItem.getFooters();
            if (footers != null) {
                arrayList = new ArrayList();
                it = footers.iterator();
                while (it.hasNext()) {
                    arrayList.add(new RecommenderGenieFooterDataModelImpl((UIRecommenderItem.StatusInfo) it.next(), this.recommenderThemer));
                }
                this._footers = arrayList;
            }
            footers2 = uiRecommenderItem.getFooters();
            if (footers2 != null && (statusInfo = (UIRecommenderItem.StatusInfo) CollectionsKt.firstOrNull(footers2)) != null) {
                this._footerDescription = statusInfo.getDescription();
                this._footerDescriptionIcon = statusInfo.getIcon();
                this._footerDescriptionIconColor = statusInfo.getIconColor();
                this._footerDescriptionIconBackgroundColor = statusInfo.getIconBackgroundColor();
                this._footerCTATitle = statusInfo.getPrompt();
                deepLink = statusInfo.getDeepLink();
                if (deepLink != null) {
                    RecommenderThemer recommenderThemer = this.recommenderThemer;
                    itineraryItem = uiRecommenderItem.getItineraryItem();
                    if (itineraryItem != null || (conflict = itineraryItem.getConflict()) == null) {
                        conflictType = null;
                    } else {
                        conflictType = conflict.getConflictType();
                    }
                    itineraryConflictType = recommenderThemer.getItineraryConflictType(String.valueOf(conflictType));
                    if (itineraryConflictType != null) {
                        conflictType2 = itineraryConflictType.getConflictType();
                    } else {
                        conflictType2 = null;
                    }
                    if (Intrinsics.areEqual(conflictType2, V3ItineraryItemConflictType.PROMPT_GUEST.getValue())) {
                        this._footerCTADeeplink = null;
                    } else {
                        this._footerCTADeeplink = ((Uri) deepLink.getTarget()).toString();
                    }
                }
                determineFooterAccessibility(statusInfo);
            }
            statusDescription = uiRecommenderItem.getStatusDescription();
            if (statusDescription != null) {
                this._subtitle = statusDescription;
            }
            statusImageURL = uiRecommenderItem.getStatusImageURL();
            if (statusImageURL != null) {
                this._bigMediaUrl = statusImageURL;
                this._bigMediaType = "STATIC";
                this._bigMediaPosition = GenieBigMediaPosition.bottom;
                this._bigMediaRatio = Float.valueOf(this.recommenderThemer.getFloat(MerlinFloatType.MobileOrderStatusImageAspectRatio));
            }
            secondaryCTALabel = uiRecommenderItem.getSecondaryCTALabel();
            if (secondaryCTALabel != null) {
                this._secondaryCTATitle = secondaryCTALabel;
                secondaryDeepLink = uiRecommenderItem.getSecondaryDeepLink();
                if (secondaryDeepLink != null) {
                    uri = (Uri) secondaryDeepLink.getTarget();
                } else {
                    uri = null;
                }
                this._secondaryCTADeeplink = String.valueOf(uri);
                this._secondaryCTAAccessibility = splitAndReplaceText(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton), String.valueOf(this._secondaryCTATitle));
            }
        } else {
            ItineraryItem itineraryItem4 = uiRecommenderItem.getItineraryItem();
            List parks2 = itineraryItem4 != null ? itineraryItem4.getParks() : null;
            Intrinsics.checkNotNull(parks2);
            if (parks2.isEmpty()) {
                this._title = URLDecoder.decode(uiRecommenderItem.getName(), "UTF-8");
                park = uiRecommenderItem.getPark();
                if (park != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (!z) {
                    list6.add(new GenieDashboardCellCardItemDescription(null, uiRecommenderItem.getPark(), uiRecommenderItem.getPark()));
                }
                startTimeHeader = uiRecommenderItem.getStartTimeHeader();
                if (startTimeHeader != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    startTime = uiRecommenderItem.getStartTime();
                    if (startTime != null) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        list5.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getStartTimeHeader(), uiRecommenderItem.getStartTime(), null, 4, null));
                    }
                }
                endTimeHeader = uiRecommenderItem.getEndTimeHeader();
                if (endTimeHeader != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    endTime = uiRecommenderItem.getEndTime();
                    if (endTime != null) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (!z9) {
                        list4.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getEndTimeHeader(), uiRecommenderItem.getEndTime(), null, 4, null));
                    }
                }
                recommendedArrivalHeader = uiRecommenderItem.getRecommendedArrivalHeader();
                if (recommendedArrivalHeader != null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    recommendedArrivalTime = uiRecommenderItem.getRecommendedArrivalTime();
                    if (recommendedArrivalTime != null) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (!z8) {
                        list3.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getRecommendedArrivalHeader(), uiRecommenderItem.getRecommendedArrivalTime(), null, 4, null));
                    }
                }
                showtimeReservationTimeHeader = uiRecommenderItem.getShowtimeReservationTimeHeader();
                if (showtimeReservationTimeHeader != null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (!z5) {
                    showtimeReservationTime = uiRecommenderItem.getShowtimeReservationTime();
                    if (showtimeReservationTime != null) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (!z7) {
                        list2.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getShowtimeReservationTimeHeader(), uiRecommenderItem.getShowtimeReservationTime(), null, 4, null));
                    }
                }
                forecastedWaitTimeHeader = uiRecommenderItem.getForecastedWaitTimeHeader();
                if (forecastedWaitTimeHeader != null) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (!z6) {
                    forecastedWaitTime = uiRecommenderItem.getForecastedWaitTime();
                    if (forecastedWaitTime != null) {
                        z11 = false;
                    }
                    if (!z11) {
                        list.add(new GenieDashboardCellCardItemDescription(uiRecommenderItem.getForecastedWaitTimeHeader(), uiRecommenderItem.getForecastedWaitTime(), null, 4, null));
                    }
                }
                footers = uiRecommenderItem.getFooters();
                if (footers != null) {
                    arrayList = new ArrayList();
                    it = footers.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new RecommenderGenieFooterDataModelImpl((UIRecommenderItem.StatusInfo) it.next(), this.recommenderThemer));
                    }
                    this._footers = arrayList;
                }
                footers2 = uiRecommenderItem.getFooters();
                if (footers2 != null) {
                    this._footerDescription = statusInfo.getDescription();
                    this._footerDescriptionIcon = statusInfo.getIcon();
                    this._footerDescriptionIconColor = statusInfo.getIconColor();
                    this._footerDescriptionIconBackgroundColor = statusInfo.getIconBackgroundColor();
                    this._footerCTATitle = statusInfo.getPrompt();
                    deepLink = statusInfo.getDeepLink();
                    if (deepLink != null) {
                        RecommenderThemer recommenderThemer2 = this.recommenderThemer;
                        itineraryItem = uiRecommenderItem.getItineraryItem();
                        if (itineraryItem != null) {
                            conflictType = null;
                        } else {
                            conflictType = null;
                        }
                        itineraryConflictType = recommenderThemer2.getItineraryConflictType(String.valueOf(conflictType));
                        if (itineraryConflictType != null) {
                            conflictType2 = itineraryConflictType.getConflictType();
                        } else {
                            conflictType2 = null;
                        }
                        if (Intrinsics.areEqual(conflictType2, V3ItineraryItemConflictType.PROMPT_GUEST.getValue())) {
                            this._footerCTADeeplink = null;
                        } else {
                            this._footerCTADeeplink = ((Uri) deepLink.getTarget()).toString();
                        }
                    }
                    determineFooterAccessibility(statusInfo);
                }
                statusDescription = uiRecommenderItem.getStatusDescription();
                if (statusDescription != null) {
                    this._subtitle = statusDescription;
                }
                statusImageURL = uiRecommenderItem.getStatusImageURL();
                if (statusImageURL != null) {
                    this._bigMediaUrl = statusImageURL;
                    this._bigMediaType = "STATIC";
                    this._bigMediaPosition = GenieBigMediaPosition.bottom;
                    this._bigMediaRatio = Float.valueOf(this.recommenderThemer.getFloat(MerlinFloatType.MobileOrderStatusImageAspectRatio));
                }
                secondaryCTALabel = uiRecommenderItem.getSecondaryCTALabel();
                if (secondaryCTALabel != null) {
                    this._secondaryCTATitle = secondaryCTALabel;
                    secondaryDeepLink = uiRecommenderItem.getSecondaryDeepLink();
                    if (secondaryDeepLink != null) {
                        uri = (Uri) secondaryDeepLink.getTarget();
                    } else {
                        uri = null;
                    }
                    this._secondaryCTADeeplink = String.valueOf(uri);
                    this._secondaryCTAAccessibility = splitAndReplaceText(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton), String.valueOf(this._secondaryCTATitle));
                }
            } else {
                ItineraryItem itineraryItem5 = uiRecommenderItem.getItineraryItem();
                if (itineraryItem5 == null || (parks = itineraryItem5.getParks()) == null) {
                    listEmptyList = null;
                } else {
                    listEmptyList = new ArrayList();
                    Iterator it2 = parks.iterator();
                    while (it2.hasNext()) {
                        String parkNameFromId = getParkNameFromId(String.valueOf((String) it2.next()));
                        if (parkNameFromId != null) {
                            listEmptyList.add(parkNameFromId);
                        }
                    }
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(listEmptyList, RecommenderConstants.NEW_LINE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                Date startDate = uiRecommenderItem.getStartDate();
                if (startDate != null ? this.time.L(startDate.getTime()) : false) {
                    RecommenderThemer recommenderThemer3 = this.recommenderThemer;
                    String itemType = uiRecommenderItem.getItemType();
                    strConvertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy = "";
                    if (itemType == null) {
                        itemType = "";
                    }
                    ItineraryPlanTypeData itineraryPlanType = recommenderThemer3.getItineraryPlanType(itemType);
                    if (itineraryPlanType != null && (description = itineraryPlanType.getDescription()) != null) {
                        strConvertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy = description;
                    }
                } else {
                    strConvertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy = this.dateTimeUtils.convertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy(String.valueOf(uiRecommenderItem.getStartDate()));
                }
                this._title = strConvertDateEMMMddHHmmssZyyyyToEEEEMMMMdyyyy;
                List<GenieDashboardCellCardItemDescription> list7 = this._description;
                if (list7 != null) {
                    list7.add(new GenieDashboardCellCardItemDescription(strJoinToString$default, null, null, 4, null));
                }
            }
        }
        this._headerIcon = uiRecommenderItem.getActivityTypeIcon();
        this._header = uiRecommenderItem.getActivityType();
        this._thumbnailUrl = uiRecommenderItem.getDashboardImageUrl();
        this._thumbnailType = RecommenderItineraryUtils.INSTANCE.convertIOSImageTypeToAndroid(uiRecommenderItem.getDashboardImageType());
        String primaryCTALabel = uiRecommenderItem.getPrimaryCTALabel();
        if (primaryCTALabel != null) {
            this._primaryCTATitle = primaryCTALabel;
            DeepLinkNavigationEntry primaryDeepLink = uiRecommenderItem.getPrimaryDeepLink();
            this._primaryCTADeeplink = String.valueOf(primaryDeepLink != null ? (Uri) primaryDeepLink.getTarget() : null);
            this._primaryCTAAccessibility = splitAndReplaceText(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton), String.valueOf(this._primaryCTATitle));
        }
        String detailsDeepLinkURL = uiRecommenderItem.getDetailsDeepLinkURL();
        if (detailsDeepLinkURL != null) {
            this._moduleDeeplink = detailsDeepLinkURL;
        }
        this._uiRecommenderItem = uiRecommenderItem;
        generatePlanAccessibility();
    }

    private final String getDeepLinkUrl(UIRecommenderItem uiRecommenderItem, RecommenderRAContent recommendedActivityData) {
        Date startDate;
        String deepLink = recommendedActivityData.getDeepLink();
        String recommendedActivityParkId = uiRecommenderItem.getRecommendedActivityParkId();
        if (recommendedActivityParkId != null && StringsKt.contains$default(deepLink, "parkId", false, 2, (Object) null)) {
            deepLink = StringUtils.getThemedString(deepLink, MapsKt.mapOf(TuplesKt.to("parkId", recommendedActivityParkId)));
        }
        if (!StringsKt.contains$default(deepLink, "date", false, 2, (Object) null) || (startDate = uiRecommenderItem.getStartDate()) == null) {
            return deepLink;
        }
        long time = startDate.getTime();
        IDateTimeUtils iDateTimeUtils = this.dateTimeUtils;
        TimeZone timeZoneF = this.time.F();
        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
        return StringUtils.getThemedString(deepLink, MapsKt.mapOf(TuplesKt.to("date", iDateTimeUtils.formatServerDate(time, "yyyy-MM-dd", timeZoneF))));
    }

    private final String getParkNameFromId(String id) {
        ItineraryParkHeaderData itineraryParkHeader = this.recommenderThemer.getItineraryParkHeader(StringsKt.substringBefore$default(id, ";entityType=", (String) null, 2, (Object) null));
        if (itineraryParkHeader != null) {
            return itineraryParkHeader.getParkName();
        }
        return null;
    }

    private final String splitAndReplaceText(String str, String str2) {
        String str3 = (String) CollectionsKt.firstOrNull(new Regex(",").split(str, 0));
        String strReplace = str3 != null ? new Regex("\\[text\\]").replace(str3, str2) : null;
        return strReplace == null ? "" : strReplace;
    }

    public final void addSectionFooter(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._sectionFooterText = value;
        this._sectionFooterIcon = this.recommenderThemer.getPeptasiaIcon(MerlinIconType.ItineraryRecommendationsDisclaimerFooterIcon).toString();
        this._sectionFooterIconColor = this.recommenderThemer.getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterIconColor);
        this._sectionFooterIconBackgroundColor = this.recommenderThemer.getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterIconBackgroundColor);
        this._sectionFooterAccessibility = this._sectionFooterText;
    }

    public final void generatePlanAccessibility() {
        List<GenieDashboardCellCardItemDescription> list;
        if (this._title != null || this._subtitle != null || (list = this._description) == null || list.isEmpty()) {
            String str = this._title;
            String str2 = str != null ? ((Object) "") + str : "";
            String str3 = this._subtitle;
            if (str3 != null) {
                if (!StringsKt.isBlank(str2)) {
                    str2 = ((Object) str2) + ", ";
                }
                str2 = ((Object) str2) + str3;
            }
            List<GenieDashboardCellCardItemDescription> list2 = this._description;
            if (list2 != null) {
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    GenieDashboardCellCardItemDescription genieDashboardCellCardItemDescription = (GenieDashboardCellCardItemDescription) obj;
                    if (!StringsKt.isBlank(str2)) {
                        str2 = ((Object) str2) + ", ";
                    }
                    str2 = ((Object) str2) + genieDashboardCellCardItemDescription.getTitle() + RecommenderConstants.SPACE + genieDashboardCellCardItemDescription.getSubtitle();
                    i = i2;
                }
            }
            this._planAccessibility = str2;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @NotNull
    /* JADX INFO: renamed from: getAnalyticsListValue, reason: from getter */
    public String get_analyticsListValue() {
        return this._analyticsListValue;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundGradientEnd, reason: from getter */
    public String get_backgroundGradientEnd() {
        return this._backgroundGradientEnd;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundGradientStart, reason: from getter */
    public String get_backgroundGradientStart() {
        return this._backgroundGradientStart;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundImageType, reason: from getter */
    public String get_backgroundImageType() {
        return this._backgroundImageType;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundImageUrl, reason: from getter */
    public String get_backgroundImageUrl() {
        return this._backgroundImageUrl;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    public List<String> getBarGradientColors() {
        return this._barGradientColors;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBigMediaPosition, reason: from getter */
    public GenieBigMediaPosition get_bigMediaPosition() {
        return this._bigMediaPosition;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBigMediaRatio, reason: from getter */
    public Float get_bigMediaRatio() {
        return this._bigMediaRatio;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBigMediaType, reason: from getter */
    public String get_bigMediaType() {
        return this._bigMediaType;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBigMediaUrl, reason: from getter */
    public String get_bigMediaUrl() {
        return this._bigMediaUrl;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getBigMediaUrlAccessibility, reason: from getter */
    public String get_bigMediaUrlAccessibility() {
        return this._bigMediaUrlAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @NotNull
    /* JADX INFO: renamed from: getCardId, reason: from getter */
    public String get_cardId() {
        return this._cardId;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @NotNull
    /* JADX INFO: renamed from: getCardType, reason: from getter */
    public GenieCardType get_cardType() {
        return this._cardType;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getDarkMode, reason: from getter */
    public Boolean get_darkMode() {
        return this._darkMode;
    }

    @Nullable
    public final DashboardTypeData getDashboardTypeData() {
        return this.dashboardTypeData;
    }

    @NotNull
    public final IDateTimeUtils getDateTimeUtils() {
        return this.dateTimeUtils;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    public List<GenieDashboardCellCardItemDescription> getDescription() {
        return this._description;
    }

    @NotNull
    public final String getDrawableFolder() {
        return this.drawableFolder;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @NotNull
    /* JADX INFO: renamed from: getDynamicModuleId, reason: from getter */
    public String get_dynamicModuleId() {
        return this._dynamicModuleId;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        return this.facilityManager;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterCTAAccessibility, reason: from getter */
    public String get_footerCTAAccessibility() {
        return this._footerCTAAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterCTAAnalyticsAction, reason: from getter */
    public String get_footerCTAAnalyticsAction() {
        return this._footerCTAAnalyticsAction;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    public Map<String, String> getFooterCTAAnalyticsData() {
        return this._footerCTAAnalyticsData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterCTABackgroundColor, reason: from getter */
    public String get_footerCTABackgroundColor() {
        return this._footerCTABackgroundColor;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterCTADeeplink, reason: from getter */
    public String get_footerCTADeeplink() {
        return this._footerCTADeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterCTATitle, reason: from getter */
    public String get_footerCTATitle() {
        return this._footerCTATitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterDescription, reason: from getter */
    public String get_footerDescription() {
        return this._footerDescription;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterDescriptionIcon, reason: from getter */
    public String get_footerDescriptionIcon() {
        return this._footerDescriptionIcon;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterDescriptionIconBackgroundColor, reason: from getter */
    public String get_footerDescriptionIconBackgroundColor() {
        return this._footerDescriptionIconBackgroundColor;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getFooterDescriptionIconColor, reason: from getter */
    public String get_footerDescriptionIconColor() {
        return this._footerDescriptionIconColor;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    public List<RecommenderGenieFooterDataModel> getFooters() {
        return this._footers;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getHeader, reason: from getter */
    public String get_header() {
        return this._header;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getHeaderIcon, reason: from getter */
    public String get_headerIcon() {
        return this._headerIcon;
    }

    @Nullable
    public final ItineraryItem getItineraryItem() {
        return this.itineraryItem;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @NotNull
    /* JADX INFO: renamed from: getMinAppVersion, reason: from getter */
    public String get_minAppVersion() {
        return this._minAppVersion;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getModuleDeepLink, reason: from getter */
    public String get_moduleDeeplink() {
        return this._moduleDeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getModuleDeeplinkAnalyticsAction, reason: from getter */
    public String get_moduleDeeplinkAnalyticsAction() {
        return this._moduleDeeplinkAnalyticsAction;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    public Map<String, String> getModuleDeeplinkAnalyticsData() {
        return this._moduleDeeplinkAnalyticsData;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        return this.picassoUtils;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @NotNull
    /* JADX INFO: renamed from: getPlanAccessibility, reason: from getter */
    public String get_planAccessibility() {
        return this._planAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTAAccessibility, reason: from getter */
    public String get_primaryCTAAccessibility() {
        return this._primaryCTAAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTAAnalyticsAction, reason: from getter */
    public String get_primaryCTAAnalyticsAction() {
        return this._primaryCTAAnalyticsAction;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    public Map<String, String> getPrimaryCTAAnalyticsData() {
        return this._primaryCTAAnalyticsData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTADeeplink, reason: from getter */
    public String get_primaryCTADeeplink() {
        return this._primaryCTADeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getPrimaryCTATitle, reason: from getter */
    public String get_primaryCTATitle() {
        return this._primaryCTATitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    public List<String> getRABullets() {
        return this._rABullets;
    }

    @Nullable
    public final UIRecommenderItem getRecommendedActivityItem() {
        return this.recommendedActivityItem;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        return this.recommenderThemer;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTAAccessibility, reason: from getter */
    public String get_secondaryCTAAccessibility() {
        return this._secondaryCTAAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTAAnalyticsAction, reason: from getter */
    public String get_secondaryCTAAnalyticsAction() {
        return this._secondaryCTAAnalyticsAction;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    public Map<String, String> getSecondaryCTAAnalyticsData() {
        return this._secondaryCTAAnalyticsData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTADeeplink, reason: from getter */
    public String get_secondaryCTADeeplink() {
        return this._secondaryCTADeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTATitle, reason: from getter */
    public String get_secondaryCTATitle() {
        return this._secondaryCTATitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSectionFooterAccessibility, reason: from getter */
    public String get_sectionFooterAccessibility() {
        return this._sectionFooterAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSectionFooterIcon, reason: from getter */
    public String get_sectionFooterIcon() {
        return this._sectionFooterIcon;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSectionFooterIconBackgroundColor, reason: from getter */
    public String get_sectionFooterIconBackgroundColor() {
        return this._sectionFooterIconBackgroundColor;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSectionFooterIconColor, reason: from getter */
    public String get_sectionFooterIconColor() {
        return this._sectionFooterIconColor;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSectionFooterText, reason: from getter */
    public String get_sectionFooterText() {
        return this._sectionFooterText;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSectionTitle, reason: from getter */
    public String get_sectionTitle() {
        return this._sectionTitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSectionTitleAccessibility, reason: from getter */
    public String get_sectionTitleAccessibility() {
        return this._sectionTitleAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getSubtitle, reason: from getter */
    public String get_subtitle() {
        return this._subtitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getThumbnailType, reason: from getter */
    public String get_thumbnailType() {
        return this._thumbnailType;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getThumbnailUrl, reason: from getter */
    public String get_thumbnailUrl() {
        return this._thumbnailUrl;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public String get_title() {
        return this._title;
    }

    @Nullable
    public final ItineraryItemAdapterTransformer getTransformer() {
        return this.transformer;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel
    @Nullable
    /* JADX INFO: renamed from: getUiRecommenderItem, reason: from getter */
    public UIRecommenderItem get_uiRecommenderItem() {
        return this._uiRecommenderItem;
    }

    @NotNull
    public final String get_analyticsListValue$recommender_lib_release() {
        return this._analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: get_backgroundColor$recommender_lib_release, reason: from getter */
    public final String get_backgroundColor() {
        return this._backgroundColor;
    }

    @Nullable
    public final String get_backgroundGradientEnd$recommender_lib_release() {
        return this._backgroundGradientEnd;
    }

    @Nullable
    public final String get_backgroundGradientStart$recommender_lib_release() {
        return this._backgroundGradientStart;
    }

    @Nullable
    public final String get_backgroundImageType$recommender_lib_release() {
        return this._backgroundImageType;
    }

    @Nullable
    public final String get_backgroundImageUrl$recommender_lib_release() {
        return this._backgroundImageUrl;
    }

    @Nullable
    public final List<String> get_barGradientColors$recommender_lib_release() {
        return this._barGradientColors;
    }

    @Nullable
    public final GenieBigMediaPosition get_bigMediaPosition$recommender_lib_release() {
        return this._bigMediaPosition;
    }

    @Nullable
    public final Float get_bigMediaRatio$recommender_lib_release() {
        return this._bigMediaRatio;
    }

    @Nullable
    public final String get_bigMediaType$recommender_lib_release() {
        return this._bigMediaType;
    }

    @Nullable
    public final String get_bigMediaUrl$recommender_lib_release() {
        return this._bigMediaUrl;
    }

    @Nullable
    public final String get_bigMediaUrlAccessibility$recommender_lib_release() {
        return this._bigMediaUrlAccessibility;
    }

    @NotNull
    public final String get_cardId$recommender_lib_release() {
        return this._cardId;
    }

    @NotNull
    public final GenieCardType get_cardType$recommender_lib_release() {
        return this._cardType;
    }

    @Nullable
    public final Boolean get_darkMode$recommender_lib_release() {
        return this._darkMode;
    }

    @Nullable
    public final List<GenieDashboardCellCardItemDescription> get_description$recommender_lib_release() {
        return this._description;
    }

    @NotNull
    public final String get_dynamicModuleId$recommender_lib_release() {
        return this._dynamicModuleId;
    }

    @Nullable
    public final String get_footerCTAAccessibility$recommender_lib_release() {
        return this._footerCTAAccessibility;
    }

    @Nullable
    public final String get_footerCTAAnalyticsAction$recommender_lib_release() {
        return this._footerCTAAnalyticsAction;
    }

    @Nullable
    public final Map<String, String> get_footerCTAAnalyticsData$recommender_lib_release() {
        return this._footerCTAAnalyticsData;
    }

    @Nullable
    public final String get_footerCTABackgroundColor$recommender_lib_release() {
        return this._footerCTABackgroundColor;
    }

    @Nullable
    public final String get_footerCTADeeplink$recommender_lib_release() {
        return this._footerCTADeeplink;
    }

    @Nullable
    public final String get_footerCTATitle$recommender_lib_release() {
        return this._footerCTATitle;
    }

    @Nullable
    public final String get_footerDescription$recommender_lib_release() {
        return this._footerDescription;
    }

    @Nullable
    public final String get_footerDescriptionIcon$recommender_lib_release() {
        return this._footerDescriptionIcon;
    }

    @Nullable
    public final String get_footerDescriptionIconBackgroundColor$recommender_lib_release() {
        return this._footerDescriptionIconBackgroundColor;
    }

    @Nullable
    public final String get_footerDescriptionIconColor$recommender_lib_release() {
        return this._footerDescriptionIconColor;
    }

    @Nullable
    public final List<RecommenderGenieFooterDataModel> get_footers$recommender_lib_release() {
        return this._footers;
    }

    @Nullable
    public final String get_header$recommender_lib_release() {
        return this._header;
    }

    @Nullable
    public final String get_headerIcon$recommender_lib_release() {
        return this._headerIcon;
    }

    /* JADX INFO: renamed from: get_isOnboardingCard$recommender_lib_release, reason: from getter */
    public final boolean get_isOnboardingCard() {
        return this._isOnboardingCard;
    }

    @NotNull
    public final String get_minAppVersion$recommender_lib_release() {
        return this._minAppVersion;
    }

    @Nullable
    public final String get_moduleDeeplink$recommender_lib_release() {
        return this._moduleDeeplink;
    }

    @Nullable
    public final String get_moduleDeeplinkAnalyticsAction$recommender_lib_release() {
        return this._moduleDeeplinkAnalyticsAction;
    }

    @Nullable
    public final Map<String, String> get_moduleDeeplinkAnalyticsData$recommender_lib_release() {
        return this._moduleDeeplinkAnalyticsData;
    }

    @NotNull
    public final String get_planAccessibility$recommender_lib_release() {
        return this._planAccessibility;
    }

    @Nullable
    public final String get_primaryCTAAccessibility$recommender_lib_release() {
        return this._primaryCTAAccessibility;
    }

    @Nullable
    public final String get_primaryCTAAnalyticsAction$recommender_lib_release() {
        return this._primaryCTAAnalyticsAction;
    }

    @Nullable
    public final Map<String, String> get_primaryCTAAnalyticsData$recommender_lib_release() {
        return this._primaryCTAAnalyticsData;
    }

    @Nullable
    public final String get_primaryCTADeeplink$recommender_lib_release() {
        return this._primaryCTADeeplink;
    }

    @Nullable
    public final String get_primaryCTATitle$recommender_lib_release() {
        return this._primaryCTATitle;
    }

    @Nullable
    public final List<String> get_rABullets$recommender_lib_release() {
        return this._rABullets;
    }

    @Nullable
    public final String get_secondaryCTAAccessibility$recommender_lib_release() {
        return this._secondaryCTAAccessibility;
    }

    @Nullable
    public final String get_secondaryCTAAnalyticsAction$recommender_lib_release() {
        return this._secondaryCTAAnalyticsAction;
    }

    @Nullable
    public final Map<String, String> get_secondaryCTAAnalyticsData$recommender_lib_release() {
        return this._secondaryCTAAnalyticsData;
    }

    @Nullable
    public final String get_secondaryCTADeeplink$recommender_lib_release() {
        return this._secondaryCTADeeplink;
    }

    @Nullable
    public final String get_secondaryCTATitle$recommender_lib_release() {
        return this._secondaryCTATitle;
    }

    @Nullable
    public final String get_sectionFooterAccessibility$recommender_lib_release() {
        return this._sectionFooterAccessibility;
    }

    @Nullable
    public final String get_sectionFooterIcon$recommender_lib_release() {
        return this._sectionFooterIcon;
    }

    @Nullable
    public final String get_sectionFooterIconBackgroundColor$recommender_lib_release() {
        return this._sectionFooterIconBackgroundColor;
    }

    @Nullable
    public final String get_sectionFooterIconColor$recommender_lib_release() {
        return this._sectionFooterIconColor;
    }

    @Nullable
    public final String get_sectionFooterText$recommender_lib_release() {
        return this._sectionFooterText;
    }

    @Nullable
    public final String get_sectionTitle$recommender_lib_release() {
        return this._sectionTitle;
    }

    @Nullable
    public final String get_sectionTitleAccessibility$recommender_lib_release() {
        return this._sectionTitleAccessibility;
    }

    @Nullable
    public final String get_subtitle$recommender_lib_release() {
        return this._subtitle;
    }

    @Nullable
    public final String get_thumbnailType$recommender_lib_release() {
        return this._thumbnailType;
    }

    @Nullable
    public final String get_thumbnailUrl$recommender_lib_release() {
        return this._thumbnailUrl;
    }

    @Nullable
    public final String get_title$recommender_lib_release() {
        return this._title;
    }

    @Nullable
    public final UIRecommenderItem get_uiRecommenderItem$recommender_lib_release() {
        return this._uiRecommenderItem;
    }

    public final void set_analyticsListValue$recommender_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._analyticsListValue = str;
    }

    public final void set_backgroundColor$recommender_lib_release(@Nullable String str) {
        this._backgroundColor = str;
    }

    public final void set_backgroundGradientEnd$recommender_lib_release(@Nullable String str) {
        this._backgroundGradientEnd = str;
    }

    public final void set_backgroundGradientStart$recommender_lib_release(@Nullable String str) {
        this._backgroundGradientStart = str;
    }

    public final void set_backgroundImageType$recommender_lib_release(@Nullable String str) {
        this._backgroundImageType = str;
    }

    public final void set_backgroundImageUrl$recommender_lib_release(@Nullable String str) {
        this._backgroundImageUrl = str;
    }

    public final void set_barGradientColors$recommender_lib_release(@Nullable List<String> list) {
        this._barGradientColors = list;
    }

    public final void set_bigMediaPosition$recommender_lib_release(@Nullable GenieBigMediaPosition genieBigMediaPosition) {
        this._bigMediaPosition = genieBigMediaPosition;
    }

    public final void set_bigMediaRatio$recommender_lib_release(@Nullable Float f) {
        this._bigMediaRatio = f;
    }

    public final void set_bigMediaType$recommender_lib_release(@Nullable String str) {
        this._bigMediaType = str;
    }

    public final void set_bigMediaUrl$recommender_lib_release(@Nullable String str) {
        this._bigMediaUrl = str;
    }

    public final void set_bigMediaUrlAccessibility$recommender_lib_release(@Nullable String str) {
        this._bigMediaUrlAccessibility = str;
    }

    public final void set_cardId$recommender_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._cardId = str;
    }

    public final void set_cardType$recommender_lib_release(@NotNull GenieCardType genieCardType) {
        Intrinsics.checkNotNullParameter(genieCardType, "<set-?>");
        this._cardType = genieCardType;
    }

    public final void set_darkMode$recommender_lib_release(@Nullable Boolean bool) {
        this._darkMode = bool;
    }

    public final void set_description$recommender_lib_release(@Nullable List<GenieDashboardCellCardItemDescription> list) {
        this._description = list;
    }

    public final void set_dynamicModuleId$recommender_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._dynamicModuleId = str;
    }

    public final void set_footerCTAAccessibility$recommender_lib_release(@Nullable String str) {
        this._footerCTAAccessibility = str;
    }

    public final void set_footerCTAAnalyticsAction$recommender_lib_release(@Nullable String str) {
        this._footerCTAAnalyticsAction = str;
    }

    public final void set_footerCTAAnalyticsData$recommender_lib_release(@Nullable Map<String, String> map) {
        this._footerCTAAnalyticsData = map;
    }

    public final void set_footerCTABackgroundColor$recommender_lib_release(@Nullable String str) {
        this._footerCTABackgroundColor = str;
    }

    public final void set_footerCTADeeplink$recommender_lib_release(@Nullable String str) {
        this._footerCTADeeplink = str;
    }

    public final void set_footerCTATitle$recommender_lib_release(@Nullable String str) {
        this._footerCTATitle = str;
    }

    public final void set_footerDescription$recommender_lib_release(@Nullable String str) {
        this._footerDescription = str;
    }

    public final void set_footerDescriptionIcon$recommender_lib_release(@Nullable String str) {
        this._footerDescriptionIcon = str;
    }

    public final void set_footerDescriptionIconBackgroundColor$recommender_lib_release(@Nullable String str) {
        this._footerDescriptionIconBackgroundColor = str;
    }

    public final void set_footerDescriptionIconColor$recommender_lib_release(@Nullable String str) {
        this._footerDescriptionIconColor = str;
    }

    public final void set_footers$recommender_lib_release(@Nullable List<RecommenderGenieFooterDataModel> list) {
        this._footers = list;
    }

    public final void set_header$recommender_lib_release(@Nullable String str) {
        this._header = str;
    }

    public final void set_headerIcon$recommender_lib_release(@Nullable String str) {
        this._headerIcon = str;
    }

    public final void set_isOnboardingCard$recommender_lib_release(boolean z) {
        this._isOnboardingCard = z;
    }

    public final void set_minAppVersion$recommender_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._minAppVersion = str;
    }

    public final void set_moduleDeeplink$recommender_lib_release(@Nullable String str) {
        this._moduleDeeplink = str;
    }

    public final void set_moduleDeeplinkAnalyticsAction$recommender_lib_release(@Nullable String str) {
        this._moduleDeeplinkAnalyticsAction = str;
    }

    public final void set_moduleDeeplinkAnalyticsData$recommender_lib_release(@Nullable Map<String, String> map) {
        this._moduleDeeplinkAnalyticsData = map;
    }

    public final void set_planAccessibility$recommender_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._planAccessibility = str;
    }

    public final void set_primaryCTAAccessibility$recommender_lib_release(@Nullable String str) {
        this._primaryCTAAccessibility = str;
    }

    public final void set_primaryCTAAnalyticsAction$recommender_lib_release(@Nullable String str) {
        this._primaryCTAAnalyticsAction = str;
    }

    public final void set_primaryCTAAnalyticsData$recommender_lib_release(@Nullable Map<String, String> map) {
        this._primaryCTAAnalyticsData = map;
    }

    public final void set_primaryCTADeeplink$recommender_lib_release(@Nullable String str) {
        this._primaryCTADeeplink = str;
    }

    public final void set_primaryCTATitle$recommender_lib_release(@Nullable String str) {
        this._primaryCTATitle = str;
    }

    public final void set_rABullets$recommender_lib_release(@Nullable List<String> list) {
        this._rABullets = list;
    }

    public final void set_secondaryCTAAccessibility$recommender_lib_release(@Nullable String str) {
        this._secondaryCTAAccessibility = str;
    }

    public final void set_secondaryCTAAnalyticsAction$recommender_lib_release(@Nullable String str) {
        this._secondaryCTAAnalyticsAction = str;
    }

    public final void set_secondaryCTAAnalyticsData$recommender_lib_release(@Nullable Map<String, String> map) {
        this._secondaryCTAAnalyticsData = map;
    }

    public final void set_secondaryCTADeeplink$recommender_lib_release(@Nullable String str) {
        this._secondaryCTADeeplink = str;
    }

    public final void set_secondaryCTATitle$recommender_lib_release(@Nullable String str) {
        this._secondaryCTATitle = str;
    }

    public final void set_sectionFooterAccessibility$recommender_lib_release(@Nullable String str) {
        this._sectionFooterAccessibility = str;
    }

    public final void set_sectionFooterIcon$recommender_lib_release(@Nullable String str) {
        this._sectionFooterIcon = str;
    }

    public final void set_sectionFooterIconBackgroundColor$recommender_lib_release(@Nullable String str) {
        this._sectionFooterIconBackgroundColor = str;
    }

    public final void set_sectionFooterIconColor$recommender_lib_release(@Nullable String str) {
        this._sectionFooterIconColor = str;
    }

    public final void set_sectionFooterText$recommender_lib_release(@Nullable String str) {
        this._sectionFooterText = str;
    }

    public final void set_sectionTitle$recommender_lib_release(@Nullable String str) {
        this._sectionTitle = str;
    }

    public final void set_sectionTitleAccessibility$recommender_lib_release(@Nullable String str) {
        this._sectionTitleAccessibility = str;
    }

    public final void set_subtitle$recommender_lib_release(@Nullable String str) {
        this._subtitle = str;
    }

    public final void set_thumbnailType$recommender_lib_release(@Nullable String str) {
        this._thumbnailType = str;
    }

    public final void set_thumbnailUrl$recommender_lib_release(@Nullable String str) {
        this._thumbnailUrl = str;
    }

    public final void set_title$recommender_lib_release(@Nullable String str) {
        this._title = str;
    }

    public final void set_uiRecommenderItem$recommender_lib_release(@Nullable UIRecommenderItem uIRecommenderItem) {
        this._uiRecommenderItem = uIRecommenderItem;
    }

    public final void updatePlanAccessibility(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._planAccessibility = value;
    }

    public final void updateSectionTitle(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._sectionTitle = value;
    }

    public /* synthetic */ RecommenderGenieCardDataModelImpl(ItineraryItem itineraryItem, Context context, RecommenderThemer recommenderThemer, String str, FacilityManager facilityManager, PicassoUtils picassoUtils, x xVar, IDateTimeUtils iDateTimeUtils, ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, String str2, UIRecommenderItem uIRecommenderItem, DashboardTypeData dashboardTypeData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(itineraryItem, context, recommenderThemer, str, facilityManager, picassoUtils, xVar, iDateTimeUtils, (i & 256) != 0 ? null : itineraryItemAdapterTransformer, (i & 512) != 0 ? null : str2, (i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : uIRecommenderItem, dashboardTypeData);
    }
}
