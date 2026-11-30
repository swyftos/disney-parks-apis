package com.disney.wdpro.facilityui.viewmodels;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facilityui.fragments.finder.GenericFacilityTypeUIModel;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.support.widget.DrawerPillButton;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.CategoryItem;
import so.FinderMapListItem;
import so.HeaderModel;
import so.LoadingState;
import so.MapConfiguration;
import so.MapDataResult;
import so.MapListData;
import so.MapPinCTA;
import so.MapPinModel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 ×\u00012\u00020\u0001:\u0002Ø\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00132\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0013H\u0002¢\u0006\u0004\b,\u0010\u0017J\u000f\u0010-\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010\u0017J\u001d\u00101\u001a\u00020\u00132\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001bH\u0002¢\u0006\u0004\b3\u0010$J\u000f\u00104\u001a\u00020\u0013H\u0002¢\u0006\u0004\b4\u0010\u0017J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u001eH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010=\u001a\u00020(H\u0002¢\u0006\u0004\b>\u0010+J\u0013\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001b0?¢\u0006\u0004\b@\u0010AJ\u0013\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001b0?¢\u0006\u0004\bB\u0010AJ\u0015\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0?¢\u0006\u0004\bD\u0010AJ'\u0010G\u001a\u001c\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020F\u0018\u00010.\u0012\u0004\u0012\u00020\u001b0E0?¢\u0006\u0004\bG\u0010AJ\u0013\u0010I\u001a\b\u0012\u0004\u0012\u00020H0?¢\u0006\u0004\bI\u0010AJ\u0013\u0010K\u001a\b\u0012\u0004\u0012\u00020J0?¢\u0006\u0004\bK\u0010AJ\u0013\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00110?¢\u0006\u0004\bL\u0010AJ\u0013\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001b0?¢\u0006\u0004\bM\u0010AJ\u0013\u0010N\u001a\b\u0012\u0004\u0012\u00020/0.¢\u0006\u0004\bN\u0010OJ\u0013\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0.¢\u0006\u0004\bQ\u0010OJ\u0013\u0010R\u001a\b\u0012\u0004\u0012\u00020/0?¢\u0006\u0004\bR\u0010AJ\u0015\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0?¢\u0006\u0004\bT\u0010AJ\u0013\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00130?¢\u0006\u0004\bU\u0010AJ\r\u0010V\u001a\u00020\u0013¢\u0006\u0004\bV\u0010\u0017J\u0013\u0010X\u001a\b\u0012\u0004\u0012\u00020(0W¢\u0006\u0004\bX\u0010YJ\u0013\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0W¢\u0006\u0004\b[\u0010YJ\u0013\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001b0?¢\u0006\u0004\b\\\u0010AJ\r\u0010]\u001a\u00020\u001b¢\u0006\u0004\b]\u0010$J\u0013\u0010_\u001a\b\u0012\u0004\u0012\u00020^0?¢\u0006\u0004\b_\u0010AJ\u0013\u0010a\u001a\b\u0012\u0004\u0012\u00020`0?¢\u0006\u0004\ba\u0010AJ\u0013\u0010c\u001a\b\u0012\u0004\u0012\u00020b0?¢\u0006\u0004\bc\u0010AJ\r\u0010d\u001a\u00020\u0013¢\u0006\u0004\bd\u0010\u0017J\u0015\u0010f\u001a\u00020\u00132\u0006\u0010e\u001a\u00020\u001b¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\u0013¢\u0006\u0004\bh\u0010\u0017J\u0015\u0010j\u001a\u00020\u00132\u0006\u0010i\u001a\u00020/¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u0013¢\u0006\u0004\bl\u0010\u0017J\r\u0010m\u001a\u00020\u0013¢\u0006\u0004\bm\u0010\u0017J\u0017\u0010o\u001a\u00020\u00132\b\b\u0002\u0010n\u001a\u00020\u001b¢\u0006\u0004\bo\u0010gJ\u0015\u0010q\u001a\u00020\u00132\u0006\u0010p\u001a\u00020H¢\u0006\u0004\bq\u0010rJ\u0015\u0010t\u001a\u00020\u00132\u0006\u0010s\u001a\u00020J¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u0004\u0018\u00010v¢\u0006\u0004\bw\u0010xJ\u001d\u0010y\u001a\u00020\u00132\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\by\u00102J!\u0010z\u001a\u00020\u00132\u0006\u0010i\u001a\u00020/2\b\b\u0002\u0010n\u001a\u00020\u001bH\u0004¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u00020\u0013¢\u0006\u0004\b|\u0010\u0017J\r\u0010}\u001a\u00020\u001b¢\u0006\u0004\b}\u0010$J\r\u0010~\u001a\u00020\u001b¢\u0006\u0004\b~\u0010$J\u0013\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020H0?¢\u0006\u0004\b\u007f\u0010AJ\u001a\u0010\u0082\u0001\u001a\f\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001e\u0010\u0086\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0085\u00010.0\u0084\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J$\u0010\u008b\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u001e0\u008a\u00010\u0084\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u0087\u0001J\u0019\u0010\u008d\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u008c\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J \u0010\u0091\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0090\u00010\u008f\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001c\u0010\u0093\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001e0\u0090\u00010?¢\u0006\u0005\b\u0093\u0001\u0010AJ\u001f\u0010\u0094\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010.0\u0084\u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0087\u0001J\u0015\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W¢\u0006\u0005\b\u0095\u0001\u0010YJ\u000f\u0010\u0096\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0096\u0001\u0010$J\u001c\u0010\u0098\u0001\u001a\u00020\u00132\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0011¢\u0006\u0005\b\u0098\u0001\u0010'J\u0017\u0010\u0099\u0001\u001a\u00020\u00132\u0006\u0010=\u001a\u00020(¢\u0006\u0005\b\u0099\u0001\u0010+J\u000f\u0010\u009a\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u009a\u0001\u0010\u0017JU\u0010 \u0001\u001a\u00020\u00132\u000b\b\u0002\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00112\u0007\u0010\u009c\u0001\u001a\u00020\u001b2\u0007\u0010\u009d\u0001\u001a\u00020\u00112\u0011\b\u0002\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010.2\u0011\b\u0002\u0010\u009f\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010.¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010£\u0001\u001a\u00020\u00132\u0010\u0010¢\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u008c\u0001¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u000f\u0010¥\u0001\u001a\u00020\u001b¢\u0006\u0005\b¥\u0001\u0010$J\u000f\u0010¦\u0001\u001a\u00020\u0013¢\u0006\u0005\b¦\u0001\u0010\u0017J\u001e\u0010¨\u0001\u001a\u00020\u00132\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110.¢\u0006\u0005\b¨\u0001\u00102J\u000f\u0010©\u0001\u001a\u00020\u0013¢\u0006\u0005\b©\u0001\u0010\u0017J\u001d\u0010«\u0001\u001a\u0004\u0018\u00010F2\u0007\u0010ª\u0001\u001a\u00020\u001eH\u0007¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0018\u0010®\u0001\u001a\u00020\u00132\u0007\u0010\u00ad\u0001\u001a\u00020\u0011¢\u0006\u0005\b®\u0001\u0010'J\u0018\u0010°\u0001\u001a\u00020\u00132\u0007\u0010¯\u0001\u001a\u00020\u0011¢\u0006\u0005\b°\u0001\u0010'J\u0018\u0010²\u0001\u001a\u00020\u00132\u0007\u0010±\u0001\u001a\u00020\u0011¢\u0006\u0005\b²\u0001\u0010'J\u0011\u0010³\u0001\u001a\u00020\u0013H\u0014¢\u0006\u0005\b³\u0001\u0010\u0017J\u001c\u0010¶\u0001\u001a\u00020\u00132\n\u0010µ\u0001\u001a\u0005\u0018\u00010´\u0001¢\u0006\u0006\b¶\u0001\u0010·\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010¸\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¹\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010º\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010»\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010¼\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010½\u0001R\u0019\u0010¾\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R'\u0010À\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001a\u0010Ã\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010¿\u0001R\u001b\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010¿\u0001R!\u0010Ç\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R!\u0010É\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010È\u0001R\u0018\u0010Ë\u0001\u001a\u00030Ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u0019\u0010Í\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u0018\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0018\u0010Õ\u0001\u001a\u00030Ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001¨\u0006Ù\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/c2;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/facilityui/datasources/a0;", "dataSourceProvider", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lto/a;", "filterSharedPreferencesWrapper", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lcom/disney/wdpro/facilityui/datasources/a0;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/monitor/v;Lto/a;Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "", "", "analyticsMap", "", "f0", "(Ljava/util/Map;)V", "O0", "()V", "b1", "Lso/i;", "mapDataResult", "", "q1", "(Lso/i;)Z", "Lso/o;", "mapPinModel", "k0", "(Lso/o;)Z", "Q", "p1", "()Z", "facilityName", "U", "(Ljava/lang/String;)V", "Lso/k;", "mapListItem", "e0", "(Lso/k;)V", "w1", "O", "", "Lso/b;", "categories", "C0", "(Ljava/util/List;)V", "t0", OlciNewRelicUtils.OLCI_ERROR_TYPE_E1, "mapPinItem", "Q0", "(Lso/o;)V", "Lcom/disney/wdpro/support/views/loading/b;", "M", "()Lcom/disney/wdpro/support/views/loading/b;", "A1", "(Lso/i;)V", "item", "P0", "Landroidx/lifecycle/m0;", "y1", "()Landroidx/lifecycle/m0;", "t1", "Lso/j;", "v0", "Lkotlin/Pair;", "Lcom/disney/wdpro/commons/utils/p;", "L", "", "K", "", "J", "z0", "r0", "N", "()Ljava/util/List;", "Lcom/disney/wdpro/facilityui/fragments/finder/x;", "X", "V", "Lso/f;", "l0", "m0", "D1", "Lcom/disney/wdpro/commons/livedata/b;", "V0", "()Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/facilityui/viewmodels/e2;", "u1", "x1", "s0", "Ljava/lang/Void;", "S0", "Lso/g;", "x0", "Lbp/a;", "y0", "resume", "isOnProperty", "Z0", "(Z)V", "D0", "categoryItem", "K0", "(Lso/b;)V", "M0", "s1", "withAnalytics", "R", "state", "B0", "(I)V", "slideOffset", "A0", "(F)V", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "i0", "()Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "Y0", "W0", "(Lso/b;Z)V", "d0", "q0", "p0", "b0", "Lcom/google/common/collect/y0;", "Lcom/disney/wdpro/support/filter/w;", "U0", "()Lcom/google/common/collect/y0;", "Landroidx/lifecycle/p0;", "Lcom/disney/wdpro/commons/utils/q;", "c0", "()Landroidx/lifecycle/p0;", "h0", "()Lcom/disney/wdpro/commons/utils/q;", "Lcom/google/common/collect/z0;", "j0", "Lep/c;", "T0", "()Lep/c;", "Landroidx/lifecycle/r0;", "", "T", "()Landroidx/lifecycle/r0;", "N0", "C1", "n0", "P", "categoryId", "loadData", "L0", "I0", "locationId", "showList", uy.c.CATEGORY, "filterNameList", "filterIdList", "v1", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "selectedClusterItem", "E0", "(Lep/c;)V", "r1", "z1", "locationIds", "Y", "J0", "it", "u0", "(Lso/o;)Lcom/disney/wdpro/commons/utils/p;", "finderAction", "g0", "trackAction", "B1", "mapType", "a1", "onCleared", "Lro/i;", "binding", "o0", "(Lro/i;)V", "Lcom/disney/wdpro/facilityui/datasources/a0;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/monitor/v;", "Lto/a;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "analyticsPreviousCategoryName", "Ljava/lang/String;", "globalAnalyticsMap", "Ljava/util/Map;", "Lcom/disney/wdpro/facilityui/datasources/z;", "mapDataSource", "Lcom/disney/wdpro/facilityui/datasources/z;", "deepLinkCategory", "deepLinkLocation", "deepLinkFilterNames", "Ljava/util/List;", "deepLinkFilterIds", "Lso/p;", "mapViewData", "Lso/p;", "fitPins", "Z", "cameraBounds", "Lcom/disney/wdpro/commons/utils/q;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "displayListLoaderRunnable", "Ljava/lang/Runnable;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/GenericMapViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,737:1\n1#2:738\n1#2:783\n566#3:739\n551#3,6:740\n566#3:748\n551#3,6:749\n566#3:759\n551#3,6:760\n296#4,2:746\n1586#4:755\n1661#4,3:756\n1807#4,3:766\n777#4:769\n873#4,2:770\n1642#4,10:772\n1915#4:782\n1916#4:784\n1652#4:785\n*S KotlinDebug\n*F\n+ 1 GenericMapViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/GenericMapViewModel\n*L\n535#1:783\n364#1:739\n364#1:740,6\n602#1:748\n602#1:749,6\n707#1:759\n707#1:760,6\n425#1:746,2\n646#1:755\n646#1:756,3\n349#1:766,3\n517#1:769\n517#1:770,2\n535#1:772,10\n535#1:782\n535#1:784\n535#1:785\n*E\n"})
public class c2 extends androidx.lifecycle.r1 {
    private static final long LOADER_DISPLAY_DELAY = 500;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private String analyticsPreviousCategoryName;

    @Nullable
    private com.disney.wdpro.commons.utils.q cameraBounds;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.a0 dataSourceProvider;

    @Nullable
    private String deepLinkCategory;

    @Nullable
    private List<String> deepLinkFilterIds;

    @Nullable
    private List<String> deepLinkFilterNames;

    @Nullable
    private String deepLinkLocation;

    @NotNull
    private final Runnable displayListLoaderRunnable;

    @NotNull
    private final to.a filterSharedPreferencesWrapper;
    private boolean fitPins;

    @Nullable
    private Map<String, String> globalAnalyticsMap;

    @NotNull
    private final Handler handler;

    @NotNull
    private final LiveConfigurations liveConfigurations;
    private com.disney.wdpro.facilityui.datasources.z mapDataSource;

    @NotNull
    private final so.p mapViewData;

    @NotNull
    private final com.disney.wdpro.commons.monitor.v reachabilityMonitor;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Inject
    public c2(@NotNull com.disney.wdpro.facilityui.datasources.a0 a0Var, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.commons.monitor.v vVar, @NotNull to.a aVar, @NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(a0Var, "dataSourceProvider");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(aVar, "filterSharedPreferencesWrapper");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.dataSourceProvider = a0Var;
        this.analyticsHelper = kVar;
        this.crashHelper = oVar;
        this.reachabilityMonitor = vVar;
        this.filterSharedPreferencesWrapper = aVar;
        this.liveConfigurations = liveConfigurations;
        this.analyticsPreviousCategoryName = "";
        this.mapViewData = new so.p(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, -1, 3, null);
        this.handler = new Handler(Looper.getMainLooper());
        this.displayListLoaderRunnable = new Runnable() { // from class: com.disney.wdpro.facilityui.viewmodels.m1
            @Override // java.lang.Runnable
            public final void run() {
                c2.W(this.a);
            }
        };
    }

    private final void A1(MapDataResult mapDataResult) {
        Map<String, String> mapC;
        if (this.mapViewData.getIsTrackedAnalyticsState()) {
            return;
        }
        List<MapPinModel> listD = mapDataResult.d();
        Integer numValueOf = listD != null ? Integer.valueOf(listD.size()) : null;
        MapConfiguration mapConfigurationC = mapDataResult.getMapConfiguration();
        if (mapConfigurationC == null || (mapC = mapConfigurationC.c()) == null) {
            return;
        }
        this.globalAnalyticsMap = mapC;
        String str = "content/finder/curated/" + ((Object) mapC.get(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapC.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), OlciAnalyticsUtils.LINK_CATEGORY_KEY) && !Intrinsics.areEqual(entry.getKey(), "assetID")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        mutableMap.put("search.results.number", String.valueOf(numValueOf));
        mutableMap.put("view.type", qo.f.INSTANCE.b(t0()));
        this.analyticsHelper.d(str, getClass().getSimpleName(), mutableMap);
        this.mapViewData.Q(true);
    }

    private final void C0(List<CategoryItem> categories) {
        this.mapViewData.J(categories);
        so.p pVar = this.mapViewData;
        List<CategoryItem> list = categories;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new GenericFacilityTypeUIModel((CategoryItem) it.next()));
        }
        pVar.M(arrayList);
        if (this.deepLinkCategory != null && !categories.isEmpty()) {
            O0();
        }
        Y0(categories);
    }

    private final void E1() throws Exception {
        if (this.mapDataSource == null) {
            throw new Exception("Call setViewType method before using other methods, setViewType method should be called just after ViewModel initialization");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F0(ep.c cVar, List list, MapPinModel oVar) {
        if (oVar == null || Math.abs(cVar.c().getLatitude() - oVar.getLatitude()) > 1.0E-4d || Math.abs(cVar.c().getLongitude() - oVar.getLongitude()) > 1.0E-4d) {
            return false;
        }
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((MapPinModel) it.next()).getUniqueId(), oVar.getUniqueId())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final com.disney.wdpro.support.views.loading.b M() {
        Integer timeout;
        ExperienceInfo.LoadingScreenModel.LoadingScreenConfig loadingScreenConfig = this.liveConfigurations.getLoadingScreenConfig();
        ExperienceInfo.LoadingScreenModel.LoadingScreenStrings loadingScreenStrings = this.liveConfigurations.getLoadingScreenStrings();
        return new com.disney.wdpro.support.views.loading.b((loadingScreenConfig == null || (timeout = loadingScreenConfig.getTimeout()) == null) ? 5 : timeout.intValue(), loadingScreenConfig != null ? loadingScreenConfig.getErrorIcon() : null, loadingScreenConfig != null ? loadingScreenConfig.getContentColor() : null, loadingScreenConfig != null ? loadingScreenConfig.getGradientColor1() : null, loadingScreenConfig != null ? loadingScreenConfig.getGradientColor2() : null, loadingScreenStrings != null ? loadingScreenStrings.getLoadingText() : null, "lottie_loader", loadingScreenStrings != null ? loadingScreenStrings.getErrorText() : null, loadingScreenStrings != null ? loadingScreenStrings.getRetryText() : null, false, 512, (DefaultConstructorMarker) null);
    }

    private final void O() {
        B1("Filter_Category");
    }

    private final void O0() {
        Object next;
        Iterator<T> it = this.mapViewData.d().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CategoryItem) next).getId(), this.deepLinkCategory));
        CategoryItem categoryItem = (CategoryItem) next;
        this.deepLinkCategory = null;
        if (categoryItem != null) {
            this.mapViewData.g().setValue(categoryItem);
            U(categoryItem.getName());
            if (this.deepLinkLocation == null || (this.deepLinkFilterNames == null && this.deepLinkFilterIds == null)) {
                this.mapViewData.z().setValue(Unit.INSTANCE);
                return;
            }
            com.disney.wdpro.facilityui.datasources.z zVar = this.mapDataSource;
            if (zVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
                zVar = null;
            }
            String str = this.deepLinkLocation;
            Intrinsics.checkNotNull(str);
            List<String> listListOf = CollectionsKt.listOf(str);
            List<String> listEmptyList = this.deepLinkFilterNames;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<String> listEmptyList2 = this.deepLinkFilterIds;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            zVar.saveFilters(listListOf, listEmptyList, listEmptyList2);
            this.deepLinkLocation = null;
            this.deepLinkFilterNames = null;
            this.deepLinkFilterIds = null;
        }
    }

    private final void P0(so.k item) {
        MapPinCTA mapPinCTA;
        Map<String, String> mapE;
        if (item instanceof FinderMapListItem) {
            FinderMapListItem dVar = (FinderMapListItem) item;
            if (Intrinsics.areEqual(dVar.getFacilityType(), "DINING")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Lazy<MapPinCTA> lazyA = dVar.a();
                if (lazyA != null && (mapPinCTA = (MapPinCTA) lazyA.getValue()) != null && (mapE = mapPinCTA.e()) != null) {
                    linkedHashMap.putAll(mapE);
                }
                String strS = dVar.getWaitTimeFacility();
                if (strS == null) {
                    strS = "";
                }
                linkedHashMap.put("search.window", strS);
                this.analyticsHelper.b("Choose_DINING", linkedHashMap);
            }
        }
    }

    private final void Q() {
        this.mapViewData.c().removeSource(this.mapViewData.u());
        this.mapViewData.m().removeSource(this.mapViewData.u());
        this.mapViewData.z().removeSource(this.filterSharedPreferencesWrapper.a());
        this.mapViewData.B().removeSource(this.mapViewData.i());
    }

    private final void Q0(MapPinModel mapPinItem) {
        com.disney.wdpro.facilityui.datasources.z zVar = this.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        final androidx.lifecycle.m0<com.disney.wdpro.facilityui.datasources.d0> m0VarUpdateTravelTimeInfo = zVar.updateTravelTimeInfo(mapPinItem);
        this.mapViewData.H().addSource(m0VarUpdateTravelTimeInfo, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.s1
            public final Object invoke(Object obj) {
                return c2.R0(this.a, m0VarUpdateTravelTimeInfo, (com.disney.wdpro.facilityui.datasources.d0) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R0(c2 c2Var, androidx.lifecycle.m0 m0Var, com.disney.wdpro.facilityui.datasources.d0 d0Var) {
        List<MapPinModel> listW = c2Var.mapViewData.w();
        if (listW != null && listW.size() == 1) {
            c2Var.mapViewData.H().setValue(listW);
        }
        if (d0Var == com.disney.wdpro.facilityui.datasources.d0.FETCHED) {
            c2Var.mapViewData.H().removeSource(m0Var);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void S(c2 c2Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeBottomSheet");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        c2Var.R(z);
    }

    private final void U(String facilityName) {
        com.google.common.collect.u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> u1VarK;
        HashMap map = new HashMap();
        map.put("entity.type", facilityName);
        map.put("view.type", qo.f.INSTANCE.b(t0()));
        d0.Companion aVar = d0.INSTANCE;
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        if (fVarH == null || (u1VarK = fVarH.d()) == null) {
            u1VarK = com.google.common.collect.o.K();
        }
        Intrinsics.checkNotNull(u1VarK);
        map.put("s.list2", aVar.f(u1VarK, facilityName));
        this.analyticsHelper.d("content/finder", getClass().getSimpleName(), map);
        map.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(c2 c2Var) {
        c2Var.mapViewData.F().setValue(Boolean.TRUE);
    }

    public static /* synthetic */ void X0(c2 c2Var, CategoryItem categoryItem, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCategory");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        c2Var.W0(categoryItem, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(androidx.lifecycle.p0 p0Var, androidx.lifecycle.m0 m0Var, List list) {
        p0Var.setValue(list);
        p0Var.removeSource(m0Var);
        return Unit.INSTANCE;
    }

    private final void b1() throws Exception {
        E1();
        this.mapViewData.g().addSource(androidx.lifecycle.q1.i(this.mapViewData.y(), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.k1
            public final Object invoke(Object obj) {
                return c2.c1(this.a, (Unit) obj);
            }
        }), new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.u1
            public final Object invoke(Object obj) {
                return c2.d1(this.a, (List) obj);
            }
        }));
        androidx.lifecycle.m0 m0VarI = androidx.lifecycle.q1.i(this.mapViewData.z(), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.v1
            public final Object invoke(Object obj) {
                return c2.f1(this.a, (Unit) obj);
            }
        });
        this.mapViewData.k().addSource(m0VarI, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.w1
            public final Object invoke(Object obj) {
                return c2.g1(this.a, (FilterState) obj);
            }
        }));
        this.mapViewData.i().addSource(m0VarI, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.x1
            public final Object invoke(Object obj) {
                return c2.h1(this.a, (FilterState) obj);
            }
        }));
        this.mapViewData.B().addSource(this.mapViewData.i(), new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.y1
            public final Object invoke(Object obj) {
                return c2.i1(this.a, (gp.q) obj);
            }
        }));
        this.mapViewData.u().addSource(androidx.lifecycle.q1.i(this.mapViewData.B(), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.z1
            public final Object invoke(Object obj) {
                return c2.j1(this.a, (Pair) obj);
            }
        }), new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.a2
            public final Object invoke(Object obj) {
                return c2.k1(this.a, (MapDataResult) obj);
            }
        }));
        this.mapViewData.c().addSource(this.mapViewData.u(), new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.b2
            public final Object invoke(Object obj) {
                return c2.l1(this.a, (List) obj);
            }
        }));
        this.mapViewData.m().addSource(this.mapViewData.u(), new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.l1
            public final Object invoke(Object obj) {
                return c2.m1(this.a, (List) obj);
            }
        }));
        this.mapViewData.z().addSource(this.filterSharedPreferencesWrapper.a(), new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.t1
            public final Object invoke(Object obj) {
                return c2.e1(this.a, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 c1(c2 c2Var, Unit unit) {
        com.disney.wdpro.facilityui.datasources.z zVar = c2Var.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        return zVar.fetchCategories();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d1(c2 c2Var, List list) {
        Intrinsics.checkNotNull(list);
        c2Var.C0(list);
        return Unit.INSTANCE;
    }

    private final void e0(so.k mapListItem) {
        MapPinCTA mapPinCTA;
        Map<String, String> mapE;
        Lazy<MapPinCTA> lazyA = mapListItem.a();
        if (lazyA != null && (mapPinCTA = (MapPinCTA) lazyA.getValue()) != null && (mapE = mapPinCTA.e()) != null) {
            this.analyticsHelper.b("List_OpenDetail", mapE);
            B1("Filter_ListViewClick");
        }
        P0(mapListItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e1(c2 c2Var, Unit unit) {
        androidx.lifecycle.p0<Unit> p0VarZ = c2Var.mapViewData.z();
        Unit unit2 = Unit.INSTANCE;
        p0VarZ.setValue(unit2);
        return unit2;
    }

    private final void f0(Map<String, String> analyticsMap) {
        Map<String, String> map = this.globalAnalyticsMap;
        if (map != null) {
            Intrinsics.checkNotNull(map);
            analyticsMap = MapsKt.plus(analyticsMap, map);
        }
        this.analyticsHelper.b("Pin_OpenDetail", analyticsMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 f1(c2 c2Var, Unit unit) {
        CategoryItem categoryItem = (CategoryItem) c2Var.mapViewData.g().getValue();
        com.disney.wdpro.facilityui.datasources.z zVar = null;
        if (categoryItem == null) {
            return null;
        }
        com.disney.wdpro.facilityui.datasources.z zVar2 = c2Var.mapDataSource;
        if (zVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
        } else {
            zVar = zVar2;
        }
        return zVar.fetchPersistentFilters(categoryItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g1(c2 c2Var, FilterState fVar) {
        c2Var.mapViewData.L(fVar);
        androidx.lifecycle.p0<Integer> p0VarK = c2Var.mapViewData.k();
        gp.q qVarC = fVar.getFacilityFilter();
        p0VarK.setValue(qVarC != null ? Integer.valueOf(qVarC.i()) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h1(c2 c2Var, FilterState fVar) {
        c2Var.mapViewData.i().setValue(fVar.getFacilityFilter());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i1(c2 c2Var, gp.q qVar) {
        CategoryItem categoryItem = (CategoryItem) c2Var.mapViewData.g().getValue();
        if (categoryItem != null) {
            c2Var.mapViewData.B().setValue(new Pair(categoryItem, qVar));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 j1(c2 c2Var, Pair pair) {
        String name;
        c2Var.handler.postDelayed(c2Var.displayListLoaderRunnable, 500L);
        CategoryItem categoryItem = (CategoryItem) pair.getFirst();
        if (categoryItem == null || (name = categoryItem.getName()) == null) {
            name = "";
        }
        if (!Intrinsics.areEqual(c2Var.analyticsPreviousCategoryName, name) || Intrinsics.areEqual(c2Var.analyticsPreviousCategoryName, "")) {
            c2Var.mapViewData.Q(true);
        } else {
            c2Var.mapViewData.Q(false);
        }
        c2Var.analyticsPreviousCategoryName = name;
        c2Var.U(name);
        com.disney.wdpro.facilityui.datasources.z zVar = c2Var.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        return zVar.fetchData((CategoryItem) pair.getFirst(), (gp.q) pair.getSecond());
    }

    private final boolean k0(MapPinModel mapPinModel) {
        return (mapPinModel.getLongitude() == 0.0d || mapPinModel.getLatitude() == 0.0d) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k1(c2 c2Var, MapDataResult iVar) {
        ArrayList arrayList;
        com.disney.wdpro.support.views.loading.b loadingViewConfiguration;
        so.p pVar = c2Var.mapViewData;
        com.disney.wdpro.facilityui.datasources.z zVar = c2Var.mapDataSource;
        com.disney.wdpro.facilityui.datasources.z zVar2 = null;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        pVar.K(zVar.cleanMapPinCacheBeforeUpdate());
        c2Var.handler.removeCallbacks(c2Var.displayListLoaderRunnable);
        if (iVar.getVersionError() != null) {
            androidx.lifecycle.r0<LoadingState> r0VarS = c2Var.mapViewData.s();
            so.a aVarF = iVar.getVersionError();
            LoadingState loadingState = (LoadingState) r0VarS.getValue();
            com.disney.wdpro.support.views.loading.b bVarB = (loadingState == null || (loadingViewConfiguration = loadingState.getLoadingViewConfiguration()) == null) ? null : com.disney.wdpro.support.views.loading.b.b(loadingViewConfiguration, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, aVarF.getErrorMessage(), (String) null, aVarF.getWithRetry(), 383, (Object) null);
            LoadingState loadingState2 = (LoadingState) r0VarS.getValue();
            r0VarS.setValue(loadingState2 != null ? LoadingState.b(loadingState2, false, false, bVarB, 3, null) : null);
            return Unit.INSTANCE;
        }
        so.p pVar2 = c2Var.mapViewData;
        MapConfiguration mapConfigurationC = iVar.getMapConfiguration();
        pVar2.N(mapConfigurationC != null ? mapConfigurationC.getHeader() : null);
        c2Var.mapViewData.F().setValue(Boolean.FALSE);
        MapConfiguration mapConfigurationC2 = iVar.getMapConfiguration();
        c2Var.fitPins = mapConfigurationC2 != null ? Intrinsics.areEqual(mapConfigurationC2.getFitPins(), Boolean.TRUE) : false;
        MapConfiguration mapConfigurationC3 = iVar.getMapConfiguration();
        c2Var.cameraBounds = mapConfigurationC3 != null ? mapConfigurationC3.getCameraBounds() : null;
        androidx.lifecycle.p0<List<MapPinModel>> p0VarU = c2Var.mapViewData.u();
        List<MapPinModel> listD = iVar.d();
        if (listD != null) {
            arrayList = new ArrayList();
            for (Object obj : listD) {
                MapPinModel oVar = (MapPinModel) obj;
                boolean zK0 = c2Var.k0(oVar);
                if (!zK0) {
                    c2Var.crashHelper.recordHandledException(new Exception("Invalid location for map pin model " + oVar.getUniqueId()));
                }
                if (zK0) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        p0VarU.setValue(arrayList);
        androidx.lifecycle.r0<Boolean> r0VarG = c2Var.mapViewData.G();
        Intrinsics.checkNotNull(iVar);
        r0VarG.setValue(Boolean.valueOf(c2Var.q1(iVar)));
        c2Var.mapViewData.r().setValue(iVar.getMapListData());
        androidx.lifecycle.r0<LoadingState> r0VarS2 = c2Var.mapViewData.s();
        LoadingState loadingState3 = (LoadingState) c2Var.mapViewData.s().getValue();
        r0VarS2.setValue(loadingState3 != null ? LoadingState.b(loadingState3, false, true, null, 5, null) : null);
        com.disney.wdpro.facilityui.datasources.z zVar3 = c2Var.mapDataSource;
        if (zVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
        } else {
            zVar2 = zVar3;
        }
        if (zVar2.shouldTrackAnalyticsState()) {
            c2Var.A1(iVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l1(c2 c2Var, List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.disney.wdpro.commons.utils.p pVarU0 = c2Var.u0((MapPinModel) it.next());
                if (pVarU0 != null) {
                    arrayList.add(pVarU0);
                }
            }
            Pair pair = (Pair) c2Var.mapViewData.c().getValue();
            if (Intrinsics.areEqual(arrayList, pair != null ? (List) pair.getFirst() : null)) {
                return Unit.INSTANCE;
            }
            c2Var.mapViewData.O(new ArrayList());
            c2Var.mapViewData.c().setValue(new Pair(arrayList, Boolean.valueOf(c2Var.p1() || c2Var.fitPins)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m1(final c2 c2Var, List list) {
        if (list != null) {
            androidx.lifecycle.p0<com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, MapPinModel>> p0VarM = c2Var.mapViewData.m();
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.q1
                public final Object invoke(Object obj) {
                    return c2.n1(this.a, (MapPinModel) obj);
                }
            };
            p0VarM.setValue(com.disney.wdpro.facilityui.util.b0.INSTANCE.a(list, new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.viewmodels.r1
                public final Object apply(Object obj) {
                    return c2.o1(function1, obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.commons.utils.p n1(c2 c2Var, MapPinModel oVar) {
        Intrinsics.checkNotNull(oVar);
        return c2Var.u0(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.commons.utils.p o1(Function1 function1, Object obj) {
        return (com.disney.wdpro.commons.utils.p) function1.invoke(obj);
    }

    private final boolean p1() {
        com.google.common.collect.y0<com.disney.wdpro.support.filter.w> y0VarE;
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        return (fVarH == null || (y0VarE = fVarH.e()) == null || y0VarE.size() <= 0) ? false : true;
    }

    private final boolean q1(MapDataResult mapDataResult) {
        MapConfiguration mapConfigurationC;
        return (mapDataResult.getMapListData() == null || (mapConfigurationC = mapDataResult.getMapConfiguration()) == null || !mapConfigurationC.getListToggle()) ? false : true;
    }

    private final boolean t0() {
        Integer num = (Integer) this.mapViewData.b().getValue();
        return num == null || num.intValue() != 5;
    }

    public static /* synthetic */ void w0(c2 c2Var, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadData");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        c2Var.loadData(str);
    }

    private final void w1() {
        B1(!t0() ? "Show_List_View" : "MapView");
    }

    public final void A0(float slideOffset) {
        this.mapViewData.a().setValue(Float.valueOf(slideOffset));
    }

    public final void B0(int state) {
        if (state == 3 || state == 4 || state == 5) {
            this.mapViewData.b().setValue(Integer.valueOf(state));
        }
    }

    public final void B1(@NotNull String trackAction) {
        com.google.common.collect.u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> u1VarK;
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        HashMap map = new HashMap();
        qo.f.Companion companion = qo.f.INSTANCE;
        map.put("view.type", companion.b(t0()));
        CategoryItem categoryItem = (CategoryItem) this.mapViewData.g().getValue();
        map.put("entity.type", String.valueOf(categoryItem != null ? categoryItem.getName() : null));
        d0.Companion aVar = d0.INSTANCE;
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        if (fVarH == null || (u1VarK = fVarH.d()) == null) {
            u1VarK = com.google.common.collect.o.K();
        }
        Intrinsics.checkNotNull(u1VarK);
        String str = (String) map.get("entity.type");
        if (str == null) {
            str = "";
        }
        map.put("s.list2", aVar.f(u1VarK, str));
        Map.Entry<String, String> entryA = companion.a();
        map.put(entryA.getKey(), entryA.getValue());
        this.analyticsHelper.b(trackAction, map);
        map.toString();
    }

    @NotNull
    public final androidx.lifecycle.p0<List<MapPinModel>> C1() {
        return this.mapViewData.H();
    }

    public final void D0() {
        this.mapViewData.E().setValue(Boolean.FALSE);
    }

    public final void D1() {
        this.mapViewData.p().setValue(Unit.INSTANCE);
    }

    public final void E0(@Nullable final ep.c<MapPinModel> selectedClusterItem) {
        this.mapViewData.P(selectedClusterItem);
        if (selectedClusterItem == null) {
            this.mapViewData.f().setValue((Object) null);
            List<MapPinModel> listW = this.mapViewData.w();
            if (listW != null) {
                listW.clear();
                return;
            }
            return;
        }
        final List<MapPinModel> listW2 = this.mapViewData.w();
        if (listW2 != null) {
            listW2.clear();
            List<MapPinModel> items = selectedClusterItem.getItems();
            if (items != null) {
                listW2.addAll(items);
            }
            com.google.common.collect.z0 z0Var = (com.google.common.collect.z0) this.mapViewData.m().getValue();
            if (z0Var != null) {
                com.google.common.collect.g0 g0VarQ = com.google.common.collect.g0.q(z0Var.C());
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.n1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(c2.F0(selectedClusterItem, listW2, (MapPinModel) obj));
                    }
                };
                g0VarQ.k(new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.viewmodels.o1
                    public final boolean apply(Object obj) {
                        return c2.G0(function1, obj);
                    }
                }).j(listW2);
                if (listW2.size() == 1) {
                    Q0(listW2.get(0));
                }
            }
        }
        MapPinModel item = selectedClusterItem.getItem();
        Map<String, String> mapA = item != null ? item.a() : null;
        if (mapA != null) {
            mapA.put("view.type", "Map");
            if (r1()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : mapA.entrySet()) {
                    if (!Intrinsics.areEqual(entry.getKey(), "entity.type") && !Intrinsics.areEqual(entry.getKey(), OlciAnalyticsUtils.ONE_SOURCE_ID_KEY) && !Intrinsics.areEqual(entry.getKey(), OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                this.analyticsHelper.b("ExpandPinStack", linkedHashMap);
            } else {
                this.analyticsHelper.b("ExpandPin", mapA);
            }
        }
        this.mapViewData.f().setValue(this.mapViewData.w());
    }

    public final void I0() {
        androidx.lifecycle.r0<LoadingState> r0VarS = this.mapViewData.s();
        LoadingState loadingState = (LoadingState) this.mapViewData.s().getValue();
        r0VarS.setValue(loadingState != null ? LoadingState.b(loadingState, true, false, null, 6, null) : null);
    }

    @NotNull
    public final androidx.lifecycle.m0<Float> J() {
        return this.mapViewData.a();
    }

    public final void J0() {
        Map<String, String> mapA;
        ep.c<MapPinModel> cVarC = this.mapViewData.C();
        if (cVarC != null) {
            this.mapViewData.q().setValue(cVarC.getItem());
            MapPinModel item = cVarC.getItem();
            if (item == null || (mapA = item.a()) == null) {
                return;
            }
            f0(mapA);
        }
    }

    @NotNull
    public final androidx.lifecycle.m0<Integer> K() {
        return this.mapViewData.b();
    }

    public final void K0(@NotNull CategoryItem categoryItem) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        resume();
        X0(this, categoryItem, false, 2, null);
        O();
        this.mapViewData.E().setValue(Boolean.FALSE);
    }

    @NotNull
    public final androidx.lifecycle.m0<Pair<List<com.disney.wdpro.commons.utils.p>, Boolean>> L() {
        return this.mapViewData.c();
    }

    public final void L0(@NotNull so.k item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.mapViewData.D().setValue(item);
        e0(item);
    }

    public final void M0() {
        w1();
        Integer num = (Integer) this.mapViewData.b().getValue();
        if (num == null || num.intValue() != 5) {
            S(this, false, 1, null);
            g0("MapView");
        } else {
            this.mapViewData.A().call();
            s1();
            g0("Show_List_View");
        }
    }

    @NotNull
    public final List<CategoryItem> N() {
        return this.mapViewData.d();
    }

    @NotNull
    public final androidx.lifecycle.m0<List<MapPinModel>> N0() {
        return this.mapViewData.x();
    }

    public final boolean P() {
        return this.mapViewData.getCleanMapPinCacheBeforeUpdate();
    }

    public final void R(boolean withAnalytics) {
        if (withAnalytics) {
            B1("Filter_CloseListViewClick");
        }
        this.mapViewData.b().setValue(5);
    }

    @NotNull
    public final androidx.lifecycle.m0<Void> S0() {
        return this.mapViewData.A();
    }

    @NotNull
    public final androidx.lifecycle.r0<List<MapPinModel>> T() {
        return this.mapViewData.f();
    }

    @Nullable
    public final ep.c<MapPinModel> T0() {
        return this.mapViewData.C();
    }

    @Nullable
    public final com.google.common.collect.y0<com.disney.wdpro.support.filter.w> U0() {
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        if (fVarH != null) {
            return fVarH.e();
        }
        return null;
    }

    @NotNull
    public final androidx.lifecycle.m0<CategoryItem> V() {
        return this.mapViewData.g();
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<so.k> V0() {
        return this.mapViewData.D();
    }

    protected final void W0(@NotNull CategoryItem categoryItem, boolean withAnalytics) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        this.mapViewData.g().setValue(categoryItem);
        this.mapViewData.z().setValue(Unit.INSTANCE);
        if (withAnalytics) {
            U(categoryItem.getName());
        }
    }

    @NotNull
    public final List<GenericFacilityTypeUIModel> X() {
        return this.mapViewData.j();
    }

    public final void Y(@NotNull List<String> locationIds) {
        Intrinsics.checkNotNullParameter(locationIds, "locationIds");
        com.disney.wdpro.facilityui.datasources.z zVar = this.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        final androidx.lifecycle.m0<List<com.disney.wdpro.commons.utils.q>> m0VarFetchSelectedFilterLocationsBounds = zVar.fetchSelectedFilterLocationsBounds(locationIds);
        final androidx.lifecycle.p0<List<com.disney.wdpro.commons.utils.q>> p0VarL = this.mapViewData.l();
        p0VarL.addSource(m0VarFetchSelectedFilterLocationsBounds, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.p1
            public final Object invoke(Object obj) {
                return c2.Z(p0VarL, m0VarFetchSelectedFilterLocationsBounds, (List) obj);
            }
        }));
    }

    public void Y0(@NotNull List<CategoryItem> categories) {
        Object next;
        Intrinsics.checkNotNullParameter(categories, "categories");
        if (this.mapViewData.g().getValue() != null || this.mapViewData.d().isEmpty()) {
            return;
        }
        Iterator<T> it = categories.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((CategoryItem) next).getIsDefault());
        CategoryItem categoryItem = (CategoryItem) next;
        if (categoryItem == null) {
            categoryItem = categories.get(0);
        }
        X0(this, categoryItem, false, 2, null);
    }

    public final void Z0(boolean isOnProperty) {
        this.mapViewData.n().setValue(Boolean.valueOf(isOnProperty));
    }

    public final void a1(@NotNull String mapType) throws Exception {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        this.mapViewData.v().setValue(mapType);
        this.mapDataSource = this.dataSourceProvider.a(mapType);
        Q();
        b1();
        androidx.lifecycle.r0<bp.a> r0VarT = this.mapViewData.t();
        com.disney.wdpro.facilityui.datasources.z zVar = this.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        r0VarT.setValue(zVar.mapBubbleCTAStyle());
        androidx.lifecycle.r0<LoadingState> r0VarS = this.mapViewData.s();
        LoadingState loadingState = (LoadingState) r0VarS.getValue();
        r0VarS.setValue(loadingState != null ? LoadingState.b(loadingState, false, false, M(), 3, null) : null);
    }

    @NotNull
    public final androidx.lifecycle.m0<Integer> b0() {
        return this.mapViewData.k();
    }

    @NotNull
    public final androidx.lifecycle.p0<List<com.disney.wdpro.commons.utils.q>> c0() {
        return this.mapViewData.l();
    }

    public final void d0() {
        B1("Filter");
    }

    public final void g0(@NotNull String finderAction) {
        Intrinsics.checkNotNullParameter(finderAction, "finderAction");
        Map<String, String> map = this.globalAnalyticsMap;
        if (map != null) {
            Map mapPlus = MapsKt.plus(map, TuplesKt.to("view.type", qo.f.INSTANCE.b(t0())));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapPlus.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            this.analyticsHelper.b(finderAction, linkedHashMap);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: h0, reason: from getter */
    public final com.disney.wdpro.commons.utils.q getCameraBounds() {
        return this.cameraBounds;
    }

    @Nullable
    public final FilterState i0() {
        return this.mapViewData.getCurrentFilterState();
    }

    @NotNull
    public final androidx.lifecycle.p0<com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, MapPinModel>> j0() {
        return this.mapViewData.m();
    }

    @NotNull
    public final androidx.lifecycle.m0<HeaderModel> l0() {
        return androidx.lifecycle.q1.e(this.mapViewData.o());
    }

    public final void loadData(@Nullable String categoryId) {
        this.mapViewData.B().setValue(new Pair(categoryId != null ? new CategoryItem(categoryId, null, null, null, false, false, 62, null) : new CategoryItem(null, null, null, null, false, false, 63, null), (Object) null));
    }

    @NotNull
    public final androidx.lifecycle.m0<Unit> m0() {
        return this.mapViewData.p();
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<MapPinModel> n0() {
        return this.mapViewData.q();
    }

    public final void o0(@Nullable ro.i binding) {
        DrawerPillButton drawerPillButton;
        if (binding == null || (drawerPillButton = binding.buttonShowList) == null) {
            return;
        }
        com.disney.wdpro.facilityui.datasources.z zVar = this.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        drawerPillButton.setVisibility(zVar.shouldDisplayShowListButton() ? 0 : 8);
    }

    protected void onCleared() {
        Q();
        super.onCleared();
    }

    public final boolean p0() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    public final boolean q0() {
        com.google.common.collect.u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> u1VarD;
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        return ((fVarH == null || (u1VarD = fVarH.d()) == null) ? 0 : u1VarD.size()) > 0;
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> r0() {
        return this.mapViewData.n();
    }

    public final boolean r1() {
        ep.c<MapPinModel> cVarC;
        List<MapPinModel> listW = this.mapViewData.w();
        return listW != null && (((cVarC = this.mapViewData.C()) != null && cVarC.a()) || listW.size() > 1);
    }

    public final void resume() {
        this.mapViewData.y().setValue(Unit.INSTANCE);
    }

    public final boolean s0() {
        Integer num = (Integer) this.mapViewData.b().getValue();
        return num != null && num.intValue() == 3;
    }

    public final void s1() {
        this.mapViewData.b().setValue(4);
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> t1() {
        return this.mapViewData.E();
    }

    @Nullable
    public final com.disney.wdpro.commons.utils.p u0(@NotNull MapPinModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (com.disney.wdpro.commons.utils.p.isLatitudeLongitudeValid(it.getLatitude(), it.getLongitude())) {
            return new com.disney.wdpro.commons.utils.p(it.getLatitude(), it.getLongitude());
        }
        new Exception("Invalid latitude longitude found in map data");
        it.getUniqueId();
        it.getLatitude();
        it.getLongitude();
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<ListError> u1() {
        return new com.disney.wdpro.commons.livedata.b<>();
    }

    @NotNull
    public final androidx.lifecycle.m0<MapListData> v0() {
        return this.mapViewData.r();
    }

    public final void v1(@Nullable String locationId, boolean showList, @NotNull String category, @Nullable List<String> filterNameList, @Nullable List<String> filterIdList) {
        List<String> list;
        List<String> list2;
        Intrinsics.checkNotNullParameter(category, uy.c.CATEGORY);
        com.disney.wdpro.facilityui.datasources.z zVar = null;
        if (showList) {
            s1();
        } else {
            S(this, false, 1, null);
        }
        this.deepLinkCategory = category;
        this.deepLinkLocation = locationId;
        this.deepLinkFilterNames = filterNameList;
        this.deepLinkFilterIds = filterIdList;
        List<String> listEmptyList = CollectionsKt.emptyList();
        String str = this.deepLinkLocation;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            listEmptyList = CollectionsKt.listOf(str);
        }
        if (!listEmptyList.isEmpty() || (((list = this.deepLinkFilterNames) != null && (!list.isEmpty())) || ((list2 = this.deepLinkFilterIds) != null && (!list2.isEmpty())))) {
            com.disney.wdpro.facilityui.datasources.z zVar2 = this.mapDataSource;
            if (zVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            } else {
                zVar = zVar2;
            }
            List<String> listEmptyList2 = this.deepLinkFilterNames;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            List<String> listEmptyList3 = this.deepLinkFilterIds;
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            zVar.saveFilters(listEmptyList, listEmptyList2, listEmptyList3);
        }
    }

    @NotNull
    public final androidx.lifecycle.m0<LoadingState> x0() {
        return androidx.lifecycle.q1.e(this.mapViewData.s());
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> x1() {
        return this.mapViewData.F();
    }

    @NotNull
    public final androidx.lifecycle.m0<bp.a> y0() {
        return this.mapViewData.t();
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> y1() {
        return this.mapViewData.G();
    }

    @NotNull
    public final androidx.lifecycle.m0<String> z0() {
        return this.mapViewData.v();
    }

    public final void z1() {
        so.p pVar = this.mapViewData;
        List<MapPinModel> listW = pVar.w();
        if (listW != null) {
            pVar.x().setValue(listW);
        }
    }
}
