package iu;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.support.widget.DrawerPillButton;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import jt.GenericFacilityTypeUIModel;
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
import ts.CategoryItem;
import ts.FinderMapListItem;
import ts.HeaderModel;
import ts.LoadingState;
import ts.MapConfiguration;
import ts.MapDataResult;
import ts.MapListData;
import ts.MapPinCTA;
import ts.MapPinModel;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 Ö\u00012\u00020\u0001:\u0002×\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00132\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0013H\u0002¢\u0006\u0004\b,\u0010\u0017J\u000f\u0010-\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010\u0017J\u001d\u00101\u001a\u00020\u00132\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001bH\u0002¢\u0006\u0004\b3\u0010$J\u000f\u00104\u001a\u00020\u0013H\u0002¢\u0006\u0004\b4\u0010\u0017J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u001eH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010=\u001a\u00020(H\u0002¢\u0006\u0004\b>\u0010+J\u0013\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001b0?¢\u0006\u0004\b@\u0010AJ\u0013\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001b0?¢\u0006\u0004\bB\u0010AJ\u0015\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0?¢\u0006\u0004\bD\u0010AJ'\u0010G\u001a\u001c\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020F\u0018\u00010.\u0012\u0004\u0012\u00020\u001b0E0?¢\u0006\u0004\bG\u0010AJ\u0013\u0010I\u001a\b\u0012\u0004\u0012\u00020H0?¢\u0006\u0004\bI\u0010AJ\u0013\u0010K\u001a\b\u0012\u0004\u0012\u00020J0?¢\u0006\u0004\bK\u0010AJ\u0013\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00110?¢\u0006\u0004\bL\u0010AJ\u0013\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001b0?¢\u0006\u0004\bM\u0010AJ\u0013\u0010N\u001a\b\u0012\u0004\u0012\u00020/0.¢\u0006\u0004\bN\u0010OJ\u0013\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0.¢\u0006\u0004\bQ\u0010OJ\u0013\u0010R\u001a\b\u0012\u0004\u0012\u00020/0?¢\u0006\u0004\bR\u0010AJ\u0015\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0?¢\u0006\u0004\bT\u0010AJ\u0013\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00130?¢\u0006\u0004\bU\u0010AJ\r\u0010V\u001a\u00020\u0013¢\u0006\u0004\bV\u0010\u0017J\u0013\u0010X\u001a\b\u0012\u0004\u0012\u00020(0W¢\u0006\u0004\bX\u0010YJ\u0013\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0W¢\u0006\u0004\b[\u0010YJ\u0013\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001b0?¢\u0006\u0004\b\\\u0010AJ\r\u0010]\u001a\u00020\u001b¢\u0006\u0004\b]\u0010$J\u0013\u0010_\u001a\b\u0012\u0004\u0012\u00020^0?¢\u0006\u0004\b_\u0010AJ\u0013\u0010a\u001a\b\u0012\u0004\u0012\u00020`0?¢\u0006\u0004\ba\u0010AJ\u0013\u0010c\u001a\b\u0012\u0004\u0012\u00020b0?¢\u0006\u0004\bc\u0010AJ\r\u0010d\u001a\u00020\u0013¢\u0006\u0004\bd\u0010\u0017J\u0015\u0010f\u001a\u00020\u00132\u0006\u0010e\u001a\u00020\u001b¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\u0013¢\u0006\u0004\bh\u0010\u0017J\u0015\u0010j\u001a\u00020\u00132\u0006\u0010i\u001a\u00020/¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u0013¢\u0006\u0004\bl\u0010\u0017J\r\u0010m\u001a\u00020\u0013¢\u0006\u0004\bm\u0010\u0017J\u0017\u0010o\u001a\u00020\u00132\b\b\u0002\u0010n\u001a\u00020\u001b¢\u0006\u0004\bo\u0010gJ\u0015\u0010q\u001a\u00020\u00132\u0006\u0010p\u001a\u00020H¢\u0006\u0004\bq\u0010rJ\u0015\u0010t\u001a\u00020\u00132\u0006\u0010s\u001a\u00020J¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u0004\u0018\u00010v¢\u0006\u0004\bw\u0010xJ\u001d\u0010y\u001a\u00020\u00132\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\by\u00102J!\u0010z\u001a\u00020\u00132\u0006\u0010i\u001a\u00020/2\b\b\u0002\u0010n\u001a\u00020\u001bH\u0004¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u00020\u0013¢\u0006\u0004\b|\u0010\u0017J\r\u0010}\u001a\u00020\u001b¢\u0006\u0004\b}\u0010$J\r\u0010~\u001a\u00020\u001b¢\u0006\u0004\b~\u0010$J\u0013\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020H0?¢\u0006\u0004\b\u007f\u0010AJ\u001a\u0010\u0082\u0001\u001a\f\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001e\u0010\u0086\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0085\u00010.0\u0084\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J$\u0010\u008b\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u001e0\u008a\u00010\u0084\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u0087\u0001J\u0019\u0010\u008d\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u008c\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J \u0010\u0091\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0090\u00010\u008f\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001c\u0010\u0093\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001e0\u0090\u00010?¢\u0006\u0005\b\u0093\u0001\u0010AJ\u001f\u0010\u0094\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010.0\u0084\u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0087\u0001J\u0015\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W¢\u0006\u0005\b\u0095\u0001\u0010YJ\u000f\u0010\u0096\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0096\u0001\u0010$J\u001c\u0010\u0098\u0001\u001a\u00020\u00132\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0011¢\u0006\u0005\b\u0098\u0001\u0010'J\u0017\u0010\u0099\u0001\u001a\u00020\u00132\u0006\u0010=\u001a\u00020(¢\u0006\u0005\b\u0099\u0001\u0010+J\u000f\u0010\u009a\u0001\u001a\u00020\u0013¢\u0006\u0005\b\u009a\u0001\u0010\u0017JU\u0010 \u0001\u001a\u00020\u00132\u000b\b\u0002\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00112\u0007\u0010\u009c\u0001\u001a\u00020\u001b2\u0007\u0010\u009d\u0001\u001a\u00020\u00112\u0011\b\u0002\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010.2\u0011\b\u0002\u0010\u009f\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010.¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010£\u0001\u001a\u00020\u00132\u0010\u0010¢\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u008c\u0001¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u000f\u0010¥\u0001\u001a\u00020\u001b¢\u0006\u0005\b¥\u0001\u0010$J\u000f\u0010¦\u0001\u001a\u00020\u0013¢\u0006\u0005\b¦\u0001\u0010\u0017J\u001e\u0010¨\u0001\u001a\u00020\u00132\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110.¢\u0006\u0005\b¨\u0001\u00102J\u000f\u0010©\u0001\u001a\u00020\u0013¢\u0006\u0005\b©\u0001\u0010\u0017J\u001d\u0010«\u0001\u001a\u0004\u0018\u00010F2\u0007\u0010ª\u0001\u001a\u00020\u001eH\u0007¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0018\u0010®\u0001\u001a\u00020\u00132\u0007\u0010\u00ad\u0001\u001a\u00020\u0011¢\u0006\u0005\b®\u0001\u0010'J\u0018\u0010°\u0001\u001a\u00020\u00132\u0007\u0010¯\u0001\u001a\u00020\u0011¢\u0006\u0005\b°\u0001\u0010'J\u0018\u0010²\u0001\u001a\u00020\u00132\u0007\u0010±\u0001\u001a\u00020\u0011¢\u0006\u0005\b²\u0001\u0010'J\u0011\u0010³\u0001\u001a\u00020\u0013H\u0014¢\u0006\u0005\b³\u0001\u0010\u0017J\u001c\u0010¶\u0001\u001a\u00020\u00132\n\u0010µ\u0001\u001a\u0005\u0018\u00010´\u0001¢\u0006\u0006\b¶\u0001\u0010·\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010¸\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¹\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010º\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010»\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010¼\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010½\u0001R\u0019\u0010¾\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R'\u0010À\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001a\u0010Ã\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010¿\u0001R\u001b\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010¿\u0001R!\u0010Ç\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R!\u0010É\u0001\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010È\u0001R\u0018\u0010Ë\u0001\u001a\u00030Ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u0018\u0010Í\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÍ\u0001\u00109R\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0018\u0010Ñ\u0001\u001a\u00030Ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010Ô\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001¨\u0006Ø\u0001"}, d2 = {"Liu/c2;", "Landroidx/lifecycle/r1;", "Lss/a0;", "dataSourceProvider", "Lqm/j;", "analyticsHelper", "Lqm/n;", "crashHelper", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lxs/a;", "filterSharedPreferencesWrapper", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lss/a0;Lqm/j;Lqm/n;Lcom/disney/wdpro/commons/monitor/v;Lxs/a;Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "", "", "analyticsMap", "", "r0", "(Ljava/util/Map;)V", "b1", "()V", "p1", "Lts/i;", "mapDataResult", "", "E1", "(Lts/i;)Z", "Lts/o;", "mapPinModel", "w0", "(Lts/o;)Z", "d0", "D1", "()Z", "facilityName", "h0", "(Ljava/lang/String;)V", "Lts/k;", "mapListItem", "q0", "(Lts/k;)V", "K1", "b0", "", "Lts/b;", "categories", "Q0", "(Ljava/util/List;)V", "F0", "S1", "mapPinItem", "e1", "(Lts/o;)V", "Lz80/b;", "Z", "()Lz80/b;", "O1", "(Lts/i;)V", "item", "c1", "Landroidx/lifecycle/m0;", "M1", "()Landroidx/lifecycle/m0;", "H1", "Lts/j;", "H0", "Lkotlin/Pair;", "Lbp/p;", "Y", "", "X", "", "W", "N0", "D0", "a0", "()Ljava/util/List;", "Ljt/x;", "k0", "i0", "Lts/f;", "x0", "y0", "R1", "Lto/b;", "j1", "()Lto/b;", "Liu/e2;", "I1", "L1", "E0", "Ljava/lang/Void;", "g1", "Lts/g;", "K0", "Lrt/a;", "M0", "d1", "isOnProperty", "n1", "(Z)V", "R0", "categoryItem", "X0", "(Lts/b;)V", "Z0", "G1", "withAnalytics", "e0", "state", "P0", "(I)V", "slideOffset", "O0", "(F)V", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "u0", "()Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "m1", "k1", "(Lts/b;Z)V", "p0", "C0", "B0", "n0", "Lcom/google/common/collect/j0;", "Le80/s;", "i1", "()Lcom/google/common/collect/j0;", "Landroidx/lifecycle/p0;", "Lbp/q;", "o0", "()Landroidx/lifecycle/p0;", "t0", "()Lbp/q;", "Lcom/google/common/collect/k0;", "v0", "Lut/c;", "h1", "()Lut/c;", "Landroidx/lifecycle/r0;", "", "g0", "()Landroidx/lifecycle/r0;", "a1", "Q1", "z0", "c0", "categoryId", "I0", "Y0", "V0", "locationId", "showList", "category", "filterNameList", "filterIdList", "J1", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "selectedClusterItem", "S0", "(Lut/c;)V", "F1", "N1", "locationIds", "l0", "W0", "it", "G0", "(Lts/o;)Lbp/p;", "finderAction", "s0", "trackAction", "P1", "mapType", "o1", "onCleared", "Lrs/i;", "binding", "A0", "(Lrs/i;)V", "Lss/a0;", "Lqm/j;", "Lqm/n;", "Lcom/disney/wdpro/commons/monitor/v;", "Lxs/a;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "analyticsPreviousCategoryName", "Ljava/lang/String;", "globalAnalyticsMap", "Ljava/util/Map;", "Lss/z;", "mapDataSource", "Lss/z;", "deepLinkCategory", "deepLinkLocation", "deepLinkFilterNames", "Ljava/util/List;", "deepLinkFilterIds", "Lts/p;", "mapViewData", "Lts/p;", "fitPins", "cameraBounds", "Lbp/q;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "displayListLoaderRunnable", "Ljava/lang/Runnable;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/GenericMapViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,737:1\n1#2:738\n1#2:783\n566#3:739\n551#3,6:740\n566#3:748\n551#3,6:749\n566#3:759\n551#3,6:760\n296#4,2:746\n1586#4:755\n1661#4,3:756\n1807#4,3:766\n777#4:769\n873#4,2:770\n1642#4,10:772\n1915#4:782\n1916#4:784\n1652#4:785\n*S KotlinDebug\n*F\n+ 1 GenericMapViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/GenericMapViewModel\n*L\n535#1:783\n364#1:739\n364#1:740,6\n602#1:748\n602#1:749,6\n707#1:759\n707#1:760,6\n425#1:746,2\n646#1:755\n646#1:756,3\n349#1:766,3\n517#1:769\n517#1:770,2\n535#1:772,10\n535#1:782\n535#1:784\n535#1:785\n*E\n"})
public class c2 extends androidx.lifecycle.r1 {
    private final qm.j analyticsHelper;
    private String analyticsPreviousCategoryName;
    private bp.q cameraBounds;
    private final qm.n crashHelper;
    private final kn0.a0 dataSourceProvider;
    private String deepLinkCategory;
    private List<String> deepLinkFilterIds;
    private List<String> deepLinkFilterNames;
    private String deepLinkLocation;
    private final Runnable displayListLoaderRunnable;
    private final xs.a filterSharedPreferencesWrapper;
    private boolean fitPins;
    private Map<String, String> globalAnalyticsMap;
    private final Handler handler;
    private final LiveConfigurations liveConfigurations;
    private kn0.z mapDataSource;
    private final ts.p mapViewData;
    private final com.disney.wdpro.commons.monitor.v reachabilityMonitor;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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
    public c2(kn0.a0 a0Var, qm.j jVar, qm.n nVar, com.disney.wdpro.commons.monitor.v vVar, xs.a aVar, LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(a0Var, "dataSourceProvider");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(aVar, "filterSharedPreferencesWrapper");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.dataSourceProvider = a0Var;
        this.analyticsHelper = jVar;
        this.crashHelper = nVar;
        this.reachabilityMonitor = vVar;
        this.filterSharedPreferencesWrapper = aVar;
        this.liveConfigurations = liveConfigurations;
        this.analyticsPreviousCategoryName = "";
        this.mapViewData = new ts.p(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, -1, 3, null);
        this.handler = new Handler(Looper.getMainLooper());
        this.displayListLoaderRunnable = new Runnable() { // from class: iu.r1
            @Override // java.lang.Runnable
            public final void run() {
                c2.j0(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A1(final c2 c2Var, List list) {
        if (list != null) {
            androidx.lifecycle.p0<com.google.common.collect.k0<bp.p, MapPinModel>> p0VarM = c2Var.mapViewData.m();
            final Function1 function1 = new Function1() { // from class: iu.p1
                public final Object invoke(Object obj) {
                    return c2.B1(this.a, (MapPinModel) obj);
                }
            };
            p0VarM.setValue(gu.d0.INSTANCE.a(list, new com.google.common.base.h() { // from class: iu.q1
                public final Object apply(Object obj) {
                    return c2.C1(function1, obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bp.p B1(c2 c2Var, MapPinModel oVar) {
        Intrinsics.checkNotNull(oVar);
        return c2Var.G0(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bp.p C1(Function1 function1, Object obj) {
        return (bp.p) function1.invoke(obj);
    }

    private final boolean D1() {
        com.google.common.collect.j0<e80.s> j0VarE;
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        return (fVarH == null || (j0VarE = fVarH.e()) == null || j0VarE.size() <= 0) ? false : true;
    }

    private final boolean E1(MapDataResult mapDataResult) {
        MapConfiguration mapConfigurationA;
        return (mapDataResult.getMapListData() == null || (mapConfigurationA = mapDataResult.getMapConfiguration()) == null || !mapConfigurationA.getListToggle()) ? false : true;
    }

    private final boolean F0() {
        Integer num = (Integer) this.mapViewData.b().getValue();
        return num == null || num.intValue() != 5;
    }

    public static /* synthetic */ void J0(c2 c2Var, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadData");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        c2Var.I0(str);
    }

    private final void K1() {
        P1(!F0() ? "Show_List_View" : "MapView");
    }

    private final void O1(MapDataResult mapDataResult) {
        Map<String, String> mapC;
        if (this.mapViewData.getIsTrackedAnalyticsState()) {
            return;
        }
        List<MapPinModel> listB = mapDataResult.b();
        Integer numValueOf = listB != null ? Integer.valueOf(listB.size()) : null;
        MapConfiguration mapConfigurationA = mapDataResult.getMapConfiguration();
        if (mapConfigurationA == null || (mapC = mapConfigurationA.c()) == null) {
            return;
        }
        this.globalAnalyticsMap = mapC;
        String str = "content/finder/curated/" + ((Object) mapC.get("page.detailname"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapC.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "link.category") && !Intrinsics.areEqual(entry.getKey(), "assetID")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> mutableMap = MapsKt.toMutableMap(linkedHashMap);
        mutableMap.put("search.results.number", String.valueOf(numValueOf));
        mutableMap.put("view.type", ps.e.INSTANCE.b(F0()));
        this.analyticsHelper.d(str, getClass().getSimpleName(), mutableMap);
        this.mapViewData.Q(true);
    }

    private final void Q0(List<CategoryItem> categories) {
        this.mapViewData.J(categories);
        ts.p pVar = this.mapViewData;
        List<CategoryItem> list = categories;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new GenericFacilityTypeUIModel((CategoryItem) it.next()));
        }
        pVar.M(arrayList);
        if (this.deepLinkCategory != null && !categories.isEmpty()) {
            b1();
        }
        m1(categories);
    }

    private final void S1() throws Exception {
        if (this.mapDataSource == null) {
            throw new Exception("Call setViewType method before using other methods, setViewType method should be called just after ViewModel initialization");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T0(ut.c cVar, List list, MapPinModel oVar) {
        if (oVar == null || Math.abs(cVar.b().getLatitude() - oVar.getLatitude()) > 1.0E-4d || Math.abs(cVar.b().getLongitude() - oVar.getLongitude()) > 1.0E-4d) {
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
    public static final boolean U0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final z80.b Z() {
        Integer timeout;
        ExperienceInfo.LoadingScreenModel.LoadingScreenConfig loadingScreenConfig = this.liveConfigurations.getLoadingScreenConfig();
        ExperienceInfo.LoadingScreenModel.LoadingScreenStrings loadingScreenStrings = this.liveConfigurations.getLoadingScreenStrings();
        return new z80.b((loadingScreenConfig == null || (timeout = loadingScreenConfig.getTimeout()) == null) ? 5 : timeout.intValue(), loadingScreenConfig != null ? loadingScreenConfig.getErrorIcon() : null, loadingScreenConfig != null ? loadingScreenConfig.getContentColor() : null, loadingScreenConfig != null ? loadingScreenConfig.getGradientColor1() : null, loadingScreenConfig != null ? loadingScreenConfig.getGradientColor2() : null, loadingScreenStrings != null ? loadingScreenStrings.getLoadingText() : null, "lottie_loader", loadingScreenStrings != null ? loadingScreenStrings.getErrorText() : null, loadingScreenStrings != null ? loadingScreenStrings.getRetryText() : null, false, Barcode.UPC_A, (DefaultConstructorMarker) null);
    }

    private final void b0() {
        P1("Filter_Category");
    }

    private final void b1() {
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
            h0(categoryItem.getName());
            if (this.deepLinkLocation == null || (this.deepLinkFilterNames == null && this.deepLinkFilterIds == null)) {
                this.mapViewData.z().setValue(Unit.INSTANCE);
                return;
            }
            kn0.z zVar = this.mapDataSource;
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
            zVar.h(listListOf, listEmptyList, listEmptyList2);
            this.deepLinkLocation = null;
            this.deepLinkFilterNames = null;
            this.deepLinkFilterIds = null;
        }
    }

    private final void c1(ts.k item) {
        MapPinCTA mapPinCTA;
        Map<String, String> mapE;
        if (item instanceof FinderMapListItem) {
            FinderMapListItem finderMapListItem = (FinderMapListItem) item;
            if (Intrinsics.areEqual(finderMapListItem.getFacilityType(), "DINING")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Lazy<MapPinCTA> lazyA = finderMapListItem.a();
                if (lazyA != null && (mapPinCTA = (MapPinCTA) lazyA.getValue()) != null && (mapE = mapPinCTA.e()) != null) {
                    linkedHashMap.putAll(mapE);
                }
                String waitTimeFacility = finderMapListItem.getWaitTimeFacility();
                if (waitTimeFacility == null) {
                    waitTimeFacility = "";
                }
                linkedHashMap.put("search.window", waitTimeFacility);
                this.analyticsHelper.b("Choose_DINING", linkedHashMap);
            }
        }
    }

    private final void d0() {
        this.mapViewData.c().removeSource(this.mapViewData.u());
        this.mapViewData.m().removeSource(this.mapViewData.u());
        this.mapViewData.z().removeSource(this.filterSharedPreferencesWrapper.a());
        this.mapViewData.B().removeSource(this.mapViewData.i());
    }

    private final void e1(MapPinModel mapPinItem) {
        kn0.z zVar = this.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        final androidx.lifecycle.m0<kn0.d0> m0VarG = zVar.g(mapPinItem);
        this.mapViewData.H().addSource(m0VarG, new b(new Function1() { // from class: iu.s1
            public final Object invoke(Object obj) {
                return c2.f1(this.a, m0VarG, (kn0.d0) obj);
            }
        }));
    }

    public static /* synthetic */ void f0(c2 c2Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeBottomSheet");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        c2Var.e0(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f1(c2 c2Var, androidx.lifecycle.m0 m0Var, kn0.d0 d0Var) {
        List<MapPinModel> listW = c2Var.mapViewData.w();
        if (listW != null && listW.size() == 1) {
            c2Var.mapViewData.H().setValue(listW);
        }
        if (d0Var == kn0.d0.FETCHED) {
            c2Var.mapViewData.H().removeSource(m0Var);
        }
        return Unit.INSTANCE;
    }

    private final void h0(String facilityName) {
        com.google.common.collect.w0<e80.r, e80.s> w0VarL;
        HashMap map = new HashMap();
        map.put("entity.type", facilityName);
        map.put("view.type", ps.e.INSTANCE.b(F0()));
        d0.Companion aVar = d0.INSTANCE;
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        if (fVarH == null || (w0VarL = fVarH.d()) == null) {
            w0VarL = com.google.common.collect.k.L();
        }
        Intrinsics.checkNotNull(w0VarL);
        map.put("s.list2", aVar.f(w0VarL, facilityName));
        this.analyticsHelper.d("content/finder", getClass().getSimpleName(), map);
        map.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(c2 c2Var) {
        c2Var.mapViewData.F().setValue(Boolean.TRUE);
    }

    public static /* synthetic */ void l1(c2 c2Var, CategoryItem categoryItem, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCategory");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        c2Var.k1(categoryItem, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(androidx.lifecycle.p0 p0Var, androidx.lifecycle.m0 m0Var, List list) {
        p0Var.setValue(list);
        p0Var.removeSource(m0Var);
        return Unit.INSTANCE;
    }

    private final void p1() throws Exception {
        S1();
        this.mapViewData.g().addSource(androidx.lifecycle.q1.i(this.mapViewData.y(), new Function1() { // from class: iu.k1
            public final Object invoke(Object obj) {
                return c2.q1(this.a, (Unit) obj);
            }
        }), new b(new Function1() { // from class: iu.u1
            public final Object invoke(Object obj) {
                return c2.r1(this.a, (List) obj);
            }
        }));
        androidx.lifecycle.m0 m0VarI = androidx.lifecycle.q1.i(this.mapViewData.z(), new Function1() { // from class: iu.v1
            public final Object invoke(Object obj) {
                return c2.t1(this.a, (Unit) obj);
            }
        });
        this.mapViewData.k().addSource(m0VarI, new b(new Function1() { // from class: iu.w1
            public final Object invoke(Object obj) {
                return c2.u1(this.a, (FilterState) obj);
            }
        }));
        this.mapViewData.i().addSource(m0VarI, new b(new Function1() { // from class: iu.x1
            public final Object invoke(Object obj) {
                return c2.v1(this.a, (FilterState) obj);
            }
        }));
        this.mapViewData.B().addSource(this.mapViewData.i(), new b(new Function1() { // from class: iu.y1
            public final Object invoke(Object obj) {
                return c2.w1(this.a, (au.q) obj);
            }
        }));
        this.mapViewData.u().addSource(androidx.lifecycle.q1.i(this.mapViewData.B(), new Function1() { // from class: iu.z1
            public final Object invoke(Object obj) {
                return c2.x1(this.a, (Pair) obj);
            }
        }), new b(new Function1() { // from class: iu.a2
            public final Object invoke(Object obj) {
                return c2.y1(this.a, (MapDataResult) obj);
            }
        }));
        this.mapViewData.c().addSource(this.mapViewData.u(), new b(new Function1() { // from class: iu.b2
            public final Object invoke(Object obj) {
                return c2.z1(this.a, (List) obj);
            }
        }));
        this.mapViewData.m().addSource(this.mapViewData.u(), new b(new Function1() { // from class: iu.l1
            public final Object invoke(Object obj) {
                return c2.A1(this.a, (List) obj);
            }
        }));
        this.mapViewData.z().addSource(this.filterSharedPreferencesWrapper.a(), new b(new Function1() { // from class: iu.t1
            public final Object invoke(Object obj) {
                return c2.s1(this.a, (Unit) obj);
            }
        }));
    }

    private final void q0(ts.k mapListItem) {
        MapPinCTA mapPinCTA;
        Map<String, String> mapE;
        Lazy<MapPinCTA> lazyA = mapListItem.a();
        if (lazyA != null && (mapPinCTA = (MapPinCTA) lazyA.getValue()) != null && (mapE = mapPinCTA.e()) != null) {
            this.analyticsHelper.b("List_OpenDetail", mapE);
            P1("Filter_ListViewClick");
        }
        c1(mapListItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 q1(c2 c2Var, Unit unit) {
        kn0.z zVar = c2Var.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        return zVar.i();
    }

    private final void r0(Map<String, String> analyticsMap) {
        Map<String, String> map = this.globalAnalyticsMap;
        if (map != null) {
            Intrinsics.checkNotNull(map);
            analyticsMap = MapsKt.plus(analyticsMap, map);
        }
        this.analyticsHelper.b("Pin_OpenDetail", analyticsMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r1(c2 c2Var, List list) {
        Intrinsics.checkNotNull(list);
        c2Var.Q0(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s1(c2 c2Var, Unit unit) {
        androidx.lifecycle.p0<Unit> p0VarZ = c2Var.mapViewData.z();
        Unit unit2 = Unit.INSTANCE;
        p0VarZ.setValue(unit2);
        return unit2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 t1(c2 c2Var, Unit unit) {
        CategoryItem categoryItem = (CategoryItem) c2Var.mapViewData.g().getValue();
        kn0.z zVar = null;
        if (categoryItem == null) {
            return null;
        }
        kn0.z zVar2 = c2Var.mapDataSource;
        if (zVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
        } else {
            zVar = zVar2;
        }
        return zVar.j(categoryItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u1(c2 c2Var, FilterState fVar) {
        c2Var.mapViewData.L(fVar);
        androidx.lifecycle.p0<Integer> p0VarK = c2Var.mapViewData.k();
        au.q qVarC = fVar.getFacilityFilter();
        p0VarK.setValue(qVarC != null ? Integer.valueOf(qVarC.h()) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v1(c2 c2Var, FilterState fVar) {
        c2Var.mapViewData.i().setValue(fVar.getFacilityFilter());
        return Unit.INSTANCE;
    }

    private final boolean w0(MapPinModel mapPinModel) {
        return (mapPinModel.getLongitude() == 0.0d || mapPinModel.getLatitude() == 0.0d) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w1(c2 c2Var, au.q qVar) {
        CategoryItem categoryItem = (CategoryItem) c2Var.mapViewData.g().getValue();
        if (categoryItem != null) {
            c2Var.mapViewData.B().setValue(new Pair(categoryItem, qVar));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 x1(c2 c2Var, Pair pair) {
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
        c2Var.h0(name);
        kn0.z zVar = c2Var.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        return zVar.f((CategoryItem) pair.getFirst(), (au.q) pair.getSecond());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y1(c2 c2Var, MapDataResult iVar) {
        ArrayList arrayList;
        z80.b loadingViewConfiguration;
        ts.p pVar = c2Var.mapViewData;
        kn0.z zVar = c2Var.mapDataSource;
        kn0.z zVar2 = null;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        pVar.K(zVar.a());
        c2Var.handler.removeCallbacks(c2Var.displayListLoaderRunnable);
        if (iVar.getVersionError() != null) {
            androidx.lifecycle.r0<LoadingState> r0VarS = c2Var.mapViewData.s();
            ts.a aVarD = iVar.getVersionError();
            LoadingState loadingState = (LoadingState) r0VarS.getValue();
            z80.b bVarB = (loadingState == null || (loadingViewConfiguration = loadingState.getLoadingViewConfiguration()) == null) ? null : z80.b.b(loadingViewConfiguration, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, aVarD.getErrorMessage(), (String) null, aVarD.getWithRetry(), 383, (Object) null);
            LoadingState loadingState2 = (LoadingState) r0VarS.getValue();
            r0VarS.setValue(loadingState2 != null ? LoadingState.b(loadingState2, false, false, bVarB, 3, null) : null);
            return Unit.INSTANCE;
        }
        ts.p pVar2 = c2Var.mapViewData;
        MapConfiguration mapConfigurationA = iVar.getMapConfiguration();
        pVar2.N(mapConfigurationA != null ? mapConfigurationA.getHeader() : null);
        c2Var.mapViewData.F().setValue(Boolean.FALSE);
        MapConfiguration mapConfigurationA2 = iVar.getMapConfiguration();
        c2Var.fitPins = mapConfigurationA2 != null ? Intrinsics.areEqual(mapConfigurationA2.getFitPins(), Boolean.TRUE) : false;
        MapConfiguration mapConfigurationA3 = iVar.getMapConfiguration();
        c2Var.cameraBounds = mapConfigurationA3 != null ? mapConfigurationA3.getCameraBounds() : null;
        androidx.lifecycle.p0<List<MapPinModel>> p0VarU = c2Var.mapViewData.u();
        List<MapPinModel> listB = iVar.b();
        if (listB != null) {
            arrayList = new ArrayList();
            for (Object obj : listB) {
                MapPinModel oVar = (MapPinModel) obj;
                boolean zW0 = c2Var.w0(oVar);
                if (!zW0) {
                    c2Var.crashHelper.recordHandledException(new Exception("Invalid location for map pin model " + oVar.getUniqueId()));
                }
                if (zW0) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        p0VarU.setValue(arrayList);
        androidx.lifecycle.r0<Boolean> r0VarG = c2Var.mapViewData.G();
        Intrinsics.checkNotNull(iVar);
        r0VarG.setValue(Boolean.valueOf(c2Var.E1(iVar)));
        c2Var.mapViewData.r().setValue(iVar.getMapListData());
        androidx.lifecycle.r0<LoadingState> r0VarS2 = c2Var.mapViewData.s();
        LoadingState loadingState3 = (LoadingState) c2Var.mapViewData.s().getValue();
        r0VarS2.setValue(loadingState3 != null ? LoadingState.b(loadingState3, false, true, null, 5, null) : null);
        kn0.z zVar3 = c2Var.mapDataSource;
        if (zVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
        } else {
            zVar2 = zVar3;
        }
        if (zVar2.c()) {
            c2Var.O1(iVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z1(c2 c2Var, List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bp.p pVarG0 = c2Var.G0((MapPinModel) it.next());
                if (pVarG0 != null) {
                    arrayList.add(pVarG0);
                }
            }
            Pair pair = (Pair) c2Var.mapViewData.c().getValue();
            if (Intrinsics.areEqual(arrayList, pair != null ? (List) pair.getFirst() : null)) {
                return Unit.INSTANCE;
            }
            c2Var.mapViewData.O(new ArrayList());
            c2Var.mapViewData.c().setValue(new Pair(arrayList, Boolean.valueOf(c2Var.D1() || c2Var.fitPins)));
        }
        return Unit.INSTANCE;
    }

    public final void A0(rs.i binding) {
        DrawerPillButton drawerPillButton;
        if (binding == null || (drawerPillButton = binding.buttonShowList) == null) {
            return;
        }
        kn0.z zVar = this.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        drawerPillButton.setVisibility(zVar.d() ? 0 : 8);
    }

    public final boolean B0() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    public final boolean C0() {
        com.google.common.collect.w0<e80.r, e80.s> w0VarD;
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        return ((fVarH == null || (w0VarD = fVarH.d()) == null) ? 0 : w0VarD.size()) > 0;
    }

    public final androidx.lifecycle.m0<Boolean> D0() {
        return this.mapViewData.n();
    }

    public final boolean E0() {
        Integer num = (Integer) this.mapViewData.b().getValue();
        return num != null && num.intValue() == 3;
    }

    public final boolean F1() {
        ut.c<MapPinModel> cVarC;
        List<MapPinModel> listW = this.mapViewData.w();
        return listW != null && (((cVarC = this.mapViewData.C()) != null && cVarC.a()) || listW.size() > 1);
    }

    public final bp.p G0(MapPinModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (bp.p.isLatitudeLongitudeValid(it.getLatitude(), it.getLongitude())) {
            return new bp.p(it.getLatitude(), it.getLongitude());
        }
        new Exception("Invalid latitude longitude found in map data");
        it.getUniqueId();
        it.getLatitude();
        it.getLongitude();
        return null;
    }

    public final void G1() {
        this.mapViewData.b().setValue(4);
    }

    public final androidx.lifecycle.m0<MapListData> H0() {
        return this.mapViewData.r();
    }

    public final androidx.lifecycle.m0<Boolean> H1() {
        return this.mapViewData.E();
    }

    public final void I0(String categoryId) {
        this.mapViewData.B().setValue(new Pair(categoryId != null ? new CategoryItem(categoryId, null, null, null, false, false, 62, null) : new CategoryItem(null, null, null, null, false, false, 63, null), (Object) null));
    }

    public final to.b<ListError> I1() {
        return new to.b<>();
    }

    public final void J1(String locationId, boolean showList, String category, List<String> filterNameList, List<String> filterIdList) {
        List<String> list;
        List<String> list2;
        Intrinsics.checkNotNullParameter(category, "category");
        kn0.z zVar = null;
        if (showList) {
            G1();
        } else {
            f0(this, false, 1, null);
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
            kn0.z zVar2 = this.mapDataSource;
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
            zVar.h(listEmptyList, listEmptyList2, listEmptyList3);
        }
    }

    public final androidx.lifecycle.m0<LoadingState> K0() {
        return androidx.lifecycle.q1.e(this.mapViewData.s());
    }

    public final androidx.lifecycle.m0<Boolean> L1() {
        return this.mapViewData.F();
    }

    public final androidx.lifecycle.m0<rt.a> M0() {
        return this.mapViewData.t();
    }

    public final androidx.lifecycle.m0<Boolean> M1() {
        return this.mapViewData.G();
    }

    public final androidx.lifecycle.m0<String> N0() {
        return this.mapViewData.v();
    }

    public final void N1() {
        ts.p pVar = this.mapViewData;
        List<MapPinModel> listW = pVar.w();
        if (listW != null) {
            pVar.x().setValue(listW);
        }
    }

    public final void O0(float slideOffset) {
        this.mapViewData.a().setValue(Float.valueOf(slideOffset));
    }

    public final void P0(int state) {
        if (state == 3 || state == 4 || state == 5) {
            this.mapViewData.b().setValue(Integer.valueOf(state));
        }
    }

    public final void P1(String trackAction) {
        com.google.common.collect.w0<e80.r, e80.s> w0VarL;
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        HashMap map = new HashMap();
        ps.e.Companion companion = ps.e.INSTANCE;
        map.put("view.type", companion.b(F0()));
        CategoryItem categoryItem = (CategoryItem) this.mapViewData.g().getValue();
        map.put("entity.type", String.valueOf(categoryItem != null ? categoryItem.getName() : null));
        d0.Companion aVar = d0.INSTANCE;
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        if (fVarH == null || (w0VarL = fVarH.d()) == null) {
            w0VarL = com.google.common.collect.k.L();
        }
        Intrinsics.checkNotNull(w0VarL);
        String str = (String) map.get("entity.type");
        if (str == null) {
            str = "";
        }
        map.put("s.list2", aVar.f(w0VarL, str));
        Map.Entry<String, String> entryA = companion.a();
        map.put(entryA.getKey(), entryA.getValue());
        this.analyticsHelper.b(trackAction, map);
        map.toString();
    }

    public final androidx.lifecycle.p0<List<MapPinModel>> Q1() {
        return this.mapViewData.H();
    }

    public final void R0() {
        this.mapViewData.E().setValue(Boolean.FALSE);
    }

    public final void R1() {
        this.mapViewData.p().setValue(Unit.INSTANCE);
    }

    public final void S0(final ut.c<MapPinModel> selectedClusterItem) {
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
            com.google.common.collect.k0 k0Var = (com.google.common.collect.k0) this.mapViewData.m().getValue();
            if (k0Var != null) {
                com.google.common.collect.x xVarM = com.google.common.collect.x.m(k0Var.C());
                final Function1 function1 = new Function1() { // from class: iu.m1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(c2.T0(selectedClusterItem, listW2, (MapPinModel) obj));
                    }
                };
                xVarM.i(new com.google.common.base.q() { // from class: iu.n1
                    public final boolean apply(Object obj) {
                        return c2.U0(function1, obj);
                    }
                }).h(listW2);
                if (listW2.size() == 1) {
                    e1(listW2.get(0));
                }
            }
        }
        MapPinModel item = selectedClusterItem.getItem();
        Map<String, String> mapA = item != null ? item.a() : null;
        if (mapA != null) {
            mapA.put("view.type", "Map");
            if (F1()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : mapA.entrySet()) {
                    if (!Intrinsics.areEqual(entry.getKey(), "entity.type") && !Intrinsics.areEqual(entry.getKey(), "onesourceid") && !Intrinsics.areEqual(entry.getKey(), "page.detailname")) {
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

    public final void V0() {
        androidx.lifecycle.r0<LoadingState> r0VarS = this.mapViewData.s();
        LoadingState loadingState = (LoadingState) this.mapViewData.s().getValue();
        r0VarS.setValue(loadingState != null ? LoadingState.b(loadingState, true, false, null, 6, null) : null);
    }

    public final androidx.lifecycle.m0<Float> W() {
        return this.mapViewData.a();
    }

    public final void W0() {
        Map<String, String> mapA;
        ut.c<MapPinModel> cVarC = this.mapViewData.C();
        if (cVarC != null) {
            this.mapViewData.q().setValue(cVarC.getItem());
            MapPinModel item = cVarC.getItem();
            if (item == null || (mapA = item.a()) == null) {
                return;
            }
            r0(mapA);
        }
    }

    public final androidx.lifecycle.m0<Integer> X() {
        return this.mapViewData.b();
    }

    public final void X0(CategoryItem categoryItem) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        d1();
        l1(this, categoryItem, false, 2, null);
        b0();
        this.mapViewData.E().setValue(Boolean.FALSE);
    }

    public final androidx.lifecycle.m0<Pair<List<bp.p>, Boolean>> Y() {
        return this.mapViewData.c();
    }

    public final void Y0(ts.k item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.mapViewData.D().setValue(item);
        q0(item);
    }

    public final void Z0() {
        K1();
        Integer num = (Integer) this.mapViewData.b().getValue();
        if (num == null || num.intValue() != 5) {
            f0(this, false, 1, null);
            s0("MapView");
        } else {
            this.mapViewData.A().call();
            G1();
            s0("Show_List_View");
        }
    }

    public final List<CategoryItem> a0() {
        return this.mapViewData.d();
    }

    public final androidx.lifecycle.m0<List<MapPinModel>> a1() {
        return this.mapViewData.x();
    }

    public final boolean c0() {
        return this.mapViewData.getCleanMapPinCacheBeforeUpdate();
    }

    public final void d1() {
        this.mapViewData.y().setValue(Unit.INSTANCE);
    }

    public final void e0(boolean withAnalytics) {
        if (withAnalytics) {
            P1("Filter_CloseListViewClick");
        }
        this.mapViewData.b().setValue(5);
    }

    public final androidx.lifecycle.r0<List<MapPinModel>> g0() {
        return this.mapViewData.f();
    }

    public final androidx.lifecycle.m0<Void> g1() {
        return this.mapViewData.A();
    }

    public final ut.c<MapPinModel> h1() {
        return this.mapViewData.C();
    }

    public final androidx.lifecycle.m0<CategoryItem> i0() {
        return this.mapViewData.g();
    }

    public final com.google.common.collect.j0<e80.s> i1() {
        FilterState fVarH = this.mapViewData.getCurrentFilterState();
        if (fVarH != null) {
            return fVarH.e();
        }
        return null;
    }

    public final to.b<ts.k> j1() {
        return this.mapViewData.D();
    }

    public final List<GenericFacilityTypeUIModel> k0() {
        return this.mapViewData.j();
    }

    protected final void k1(CategoryItem categoryItem, boolean withAnalytics) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        this.mapViewData.g().setValue(categoryItem);
        this.mapViewData.z().setValue(Unit.INSTANCE);
        if (withAnalytics) {
            h0(categoryItem.getName());
        }
    }

    public final void l0(List<String> locationIds) {
        Intrinsics.checkNotNullParameter(locationIds, "locationIds");
        kn0.z zVar = this.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        final androidx.lifecycle.m0<List<bp.q>> m0VarE = zVar.e(locationIds);
        final androidx.lifecycle.p0<List<bp.q>> p0VarL = this.mapViewData.l();
        p0VarL.addSource(m0VarE, new b(new Function1() { // from class: iu.o1
            public final Object invoke(Object obj) {
                return c2.m0(p0VarL, m0VarE, (List) obj);
            }
        }));
    }

    public void m1(List<CategoryItem> categories) {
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
        l1(this, categoryItem, false, 2, null);
    }

    public final androidx.lifecycle.m0<Integer> n0() {
        return this.mapViewData.k();
    }

    public final void n1(boolean isOnProperty) {
        this.mapViewData.n().setValue(Boolean.valueOf(isOnProperty));
    }

    public final androidx.lifecycle.p0<List<bp.q>> o0() {
        return this.mapViewData.l();
    }

    public final void o1(String mapType) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        this.mapViewData.v().setValue(mapType);
        this.mapDataSource = this.dataSourceProvider.a(mapType);
        d0();
        p1();
        androidx.lifecycle.r0<rt.a> r0VarT = this.mapViewData.t();
        kn0.z zVar = this.mapDataSource;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDataSource");
            zVar = null;
        }
        r0VarT.setValue(zVar.b());
        androidx.lifecycle.r0<LoadingState> r0VarS = this.mapViewData.s();
        LoadingState loadingState = (LoadingState) r0VarS.getValue();
        r0VarS.setValue(loadingState != null ? LoadingState.b(loadingState, false, false, Z(), 3, null) : null);
    }

    protected void onCleared() {
        d0();
        super.onCleared();
    }

    public final void p0() {
        P1("Filter");
    }

    public final void s0(String finderAction) {
        Intrinsics.checkNotNullParameter(finderAction, "finderAction");
        Map<String, String> map = this.globalAnalyticsMap;
        if (map != null) {
            Map mapPlus = MapsKt.plus(map, TuplesKt.to("view.type", ps.e.INSTANCE.b(F0())));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapPlus.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "page.detailname")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            this.analyticsHelper.b(finderAction, linkedHashMap);
        }
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public final bp.q getCameraBounds() {
        return this.cameraBounds;
    }

    public final FilterState u0() {
        return this.mapViewData.getCurrentFilterState();
    }

    public final androidx.lifecycle.p0<com.google.common.collect.k0<bp.p, MapPinModel>> v0() {
        return this.mapViewData.m();
    }

    public final androidx.lifecycle.m0<HeaderModel> x0() {
        return androidx.lifecycle.q1.e(this.mapViewData.o());
    }

    public final androidx.lifecycle.m0<Unit> y0() {
        return this.mapViewData.p();
    }

    public final to.b<MapPinModel> z0() {
        return this.mapViewData.q();
    }
}
