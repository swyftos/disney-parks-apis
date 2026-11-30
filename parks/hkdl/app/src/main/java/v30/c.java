package v30;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.payments.models.h;
import com.disney.wdpro.payments.models.l;
import com.disney.wdpro.payments.models.m;
import com.disney.wdpro.payments.models.n;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import r30.BasicCardDetails;
import r30.DisplayCard;
import t30.j;
import t30.k;
import t30.r;
import t30.s;
import t30.y;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 \u008b\u00022\u00020\u00012\u00020\u0002:\u0002\u008c\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J'\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010\"J/\u0010%\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&J/\u0010'\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010&J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\u00032\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00032\u0006\u0010-\u001a\u000200H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00032\u0006\u0010-\u001a\u000203H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00032\u0006\u0010-\u001a\u000206H\u0007¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00032\u0006\u0010-\u001a\u000209H\u0007¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010-\u001a\u00020<H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00032\u0006\u0010-\u001a\u00020?H\u0007¢\u0006\u0004\b@\u0010AJ'\u0010F\u001a\u00020\u00032\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020BH\u0016¢\u0006\u0004\bF\u0010GJ'\u0010I\u001a\u00020\u00032\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ5\u0010P\u001a\u00020\u00032\u0006\u0010K\u001a\u00020B2\u0006\u0010L\u001a\u00020B2\u0006\u0010M\u001a\u00020B2\u0006\u0010N\u001a\u00020B2\u0006\u0010O\u001a\u00020B¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\u00020\u00032\u0006\u0010T\u001a\u00020\u0016¢\u0006\u0004\bU\u0010\u0019J\r\u0010V\u001a\u00020\u0003¢\u0006\u0004\bV\u0010\u0005J\r\u0010W\u001a\u00020\u0003¢\u0006\u0004\bW\u0010\u0005J\r\u0010X\u001a\u00020\u0003¢\u0006\u0004\bX\u0010\u0005J\r\u0010Y\u001a\u00020\u0003¢\u0006\u0004\bY\u0010\u0005J\u0015\u0010Z\u001a\u00020\u00032\u0006\u0010K\u001a\u00020B¢\u0006\u0004\bZ\u0010[J\u0015\u0010\\\u001a\u00020\b2\u0006\u0010K\u001a\u00020B¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\u00032\u0006\u0010K\u001a\u00020B¢\u0006\u0004\b^\u0010[J\u0017\u0010_\u001a\u00020\u00032\u0006\u0010K\u001a\u00020BH\u0000¢\u0006\u0004\b_\u0010[J\r\u0010`\u001a\u00020\u0003¢\u0006\u0004\b`\u0010\u0005J\r\u0010a\u001a\u00020\u0003¢\u0006\u0004\ba\u0010\u0005J)\u0010d\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010b\u001a\u00020\b2\b\b\u0002\u0010c\u001a\u00020\b¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020\b¢\u0006\u0004\bf\u0010\u0015J\r\u0010g\u001a\u00020\b¢\u0006\u0004\bg\u0010\u0015J\u0015\u0010h\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bh\u0010SJ\u0015\u0010j\u001a\u00020\b2\u0006\u0010i\u001a\u00020\u0006¢\u0006\u0004\bj\u0010\nJ\u0015\u0010k\u001a\u00020\b2\u0006\u0010i\u001a\u00020\u0006¢\u0006\u0004\bk\u0010\nJ\r\u0010l\u001a\u00020\b¢\u0006\u0004\bl\u0010\u0015J\u0017\u0010n\u001a\u00020\u00032\b\b\u0002\u0010m\u001a\u00020\b¢\u0006\u0004\bn\u0010oJ\u0015\u0010p\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bp\u0010SJ\u001f\u0010q\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010c\u001a\u00020\b¢\u0006\u0004\bq\u0010rJ\u001f\u0010t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010s\u001a\u00020\b¢\u0006\u0004\bt\u0010rJ\u0015\u0010u\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bu\u0010SJ\u0015\u0010v\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bv\u0010SJ\u001f\u0010x\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010w\u001a\u00020\b¢\u0006\u0004\bx\u0010rJ\u0013\u0010z\u001a\b\u0012\u0004\u0012\u00020y0\r¢\u0006\u0004\bz\u0010*J8\u0010\u0080\u0001\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010|\u001a\u0004\u0018\u00010{2\u0012\u0010\u007f\u001a\n\u0012\u0006\b\u0001\u0012\u00020~0}\"\u00020~¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J&\u0010\u0085\u0001\u001a\u00020\u00032\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0082\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0010\u0010\u0087\u0001\u001a\u00020B¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0010\u0010\u0089\u0001\u001a\u00020B¢\u0006\u0006\b\u0089\u0001\u0010\u0088\u0001J\u0017\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u008a\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0017\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u008a\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008c\u0001J\u0018\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u008a\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u008c\u0001J\u001c\u0010\u0091\u0001\u001a\u00020\u00032\b\u0010\u0090\u0001\u001a\u00030\u008e\u0001H\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001d\u0010\u0093\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u008a\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u008c\u0001J\u0010\u0010\u0094\u0001\u001a\u00020\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001f\u0010\u0098\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u00010\u008a\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u008c\u0001J\u0018\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u008a\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u008c\u0001J\u0018\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u008a\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u008c\u0001J\u000f\u0010\u009c\u0001\u001a\u00020\b¢\u0006\u0005\b\u009c\u0001\u0010\u0015J\u0017\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u008a\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u008c\u0001J\u0015\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0005\b\u009e\u0001\u0010*J\u0015\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0005\b\u009f\u0001\u0010*J\u0015\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0005\b \u0001\u0010*J\u0015\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0005\b¡\u0001\u0010*J\u000f\u0010¢\u0001\u001a\u00020\b¢\u0006\u0005\b¢\u0001\u0010\u0015J\u000f\u0010£\u0001\u001a\u00020\b¢\u0006\u0005\b£\u0001\u0010\u0015J\u000f\u0010¤\u0001\u001a\u00020\u0003¢\u0006\u0005\b¤\u0001\u0010\u0005J\u000f\u0010¥\u0001\u001a\u00020\b¢\u0006\u0005\b¥\u0001\u0010\u0015J\u0015\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\r¢\u0006\u0005\b¦\u0001\u0010*J\u000f\u0010§\u0001\u001a\u00020\u0003¢\u0006\u0005\b§\u0001\u0010\u0005J\u0014\u0010¨\u0001\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010«\u0001\u001a\u00030ª\u0001¢\u0006\u0006\b«\u0001\u0010¬\u0001J$\u0010¯\u0001\u001a\u0004\u0018\u00010B2\u0007\u0010\u00ad\u0001\u001a\u00020\b2\u0007\u0010®\u0001\u001a\u00020\b¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0015\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0005\b±\u0001\u0010*J\u0010\u0010²\u0001\u001a\u00020B¢\u0006\u0006\b²\u0001\u0010\u0088\u0001J\u000f\u0010³\u0001\u001a\u00020\u0003¢\u0006\u0005\b³\u0001\u0010\u0005R\u0018\u0010µ\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R'\u0010·\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0005\b¹\u0001\u0010\u0015\"\u0005\bº\u0001\u0010oR'\u0010»\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b»\u0001\u0010¸\u0001\u001a\u0005\b¼\u0001\u0010\u0015\"\u0005\b½\u0001\u0010oR'\u0010¾\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¾\u0001\u0010¸\u0001\u001a\u0005\b¾\u0001\u0010\u0015\"\u0005\b¿\u0001\u0010oR(\u0010À\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010\u0095\u0001\"\u0005\bÃ\u0001\u0010\u0019R'\u0010Ä\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÄ\u0001\u0010¸\u0001\u001a\u0005\bÅ\u0001\u0010\u0015\"\u0005\bÆ\u0001\u0010oR\u0019\u0010Ç\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010É\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010È\u0001R\u0019\u0010Ê\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010È\u0001R$\u0010Ë\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R)\u0010Î\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0Í\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R$\u0010Ò\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ì\u0001R)\u0010Ó\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0Í\u00018\u0006¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Ï\u0001\u001a\u0006\bÔ\u0001\u0010Ñ\u0001R#\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060Í\u00018\u0006¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ï\u0001\u001a\u0006\bÖ\u0001\u0010Ñ\u0001R*\u0010×\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00030\u0096\u00010Í\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0001\u0010Ï\u0001\u001a\u0006\bØ\u0001\u0010Ñ\u0001R+\u0010Ù\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u008e\u00010\u0096\u00010Í\u00018\u0006¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ï\u0001\u001a\u0006\bÚ\u0001\u0010Ñ\u0001R*\u0010Û\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00030\u0096\u00010Í\u00018\u0006¢\u0006\u0010\n\u0006\bÛ\u0001\u0010Ï\u0001\u001a\u0006\bÜ\u0001\u0010Ñ\u0001R*\u0010Ý\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u0096\u00010Í\u00018\u0006¢\u0006\u0010\n\u0006\bÝ\u0001\u0010Ï\u0001\u001a\u0006\bÞ\u0001\u0010Ñ\u0001R+\u0010ß\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u008e\u00010\u0096\u00010Í\u00018\u0006¢\u0006\u0010\n\u0006\bß\u0001\u0010Ï\u0001\u001a\u0006\bà\u0001\u0010Ñ\u0001R\u001e\u0010á\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010Ì\u0001R#\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160Í\u00018\u0006¢\u0006\u0010\n\u0006\bâ\u0001\u0010Ï\u0001\u001a\u0006\bã\u0001\u0010Ñ\u0001R%\u0010ä\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0082\u00010\r0\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010Ì\u0001R*\u0010å\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0082\u00010\r0Í\u00018\u0006¢\u0006\u0010\n\u0006\bå\u0001\u0010Ï\u0001\u001a\u0006\b¸\u0001\u0010Ñ\u0001R\u0019\u0010æ\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010È\u0001R\u001f\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010Ì\u0001R,\u0010è\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u008a\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bè\u0001\u0010Ì\u0001\u001a\u0006\bé\u0001\u0010\u008c\u0001R\u001e\u0010ê\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010Ì\u0001R\u001f\u0010ë\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010Ì\u0001R\u001e\u0010ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010Ì\u0001R\u001f\u0010í\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010Ì\u0001R\u001e\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010Ì\u0001R#\u0010ï\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u008a\u00018\u0006¢\u0006\u0010\n\u0006\bï\u0001\u0010Ì\u0001\u001a\u0006\bð\u0001\u0010\u008c\u0001R,\u0010ò\u0001\u001a\u0005\u0018\u00010ñ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R&\u0010ø\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u00010\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010Ì\u0001R\u001a\u0010ù\u0001\u001a\u00030ª\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u001d\u0010û\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u001f\u0010ý\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010ü\u0001R\u001f\u0010þ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ü\u0001R\u001f\u0010ÿ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010ü\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010¸\u0001R\u0019\u0010\u0081\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010¸\u0001R\u0019\u0010\u0082\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010Á\u0001R\u0019\u0010\u0083\u0002\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010Á\u0001R'\u0010\u0084\u0002\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0084\u0002\u0010¸\u0001\u001a\u0005\b\u0085\u0002\u0010\u0015\"\u0005\b\u0086\u0002\u0010oR\u0019\u0010\u0087\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010¸\u0001R\u0019\u0010\u0088\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010¸\u0001R\u0013\u0010\u008a\u0002\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010\u0015¨\u0006\u008d\u0002"}, d2 = {"Lv30/c;", "Landroidx/lifecycle/r1;", "Lt30/s;", "", "d1", "()V", "Lr30/b;", "card", "", "C1", "(Lr30/b;)Z", "Lg30/a;", "type", "", "G0", "(Lg30/a;)Ljava/util/List;", "display", "Lr30/a;", "U", "(Lr30/b;)Lr30/a;", "Y", "()Z", "", "delta", "S", "(D)V", "R", "amount", "M", "", "CcNum", "GcNum", "RcNum", "a1", "(III)Z", "Z0", "ccDecline", "V0", "(IIIZ)Z", "U0", "", "t0", "()Ljava/util/List;", "s0", "Lq30/c;", "event", "onPreviewLoaded", "(Lq30/c;)V", "Lq30/e;", "onSessionLoaded", "(Lq30/e;)V", "Lq30/g;", "onPaymentDone", "(Lq30/g;)V", "Lq30/l;", "onCardsUpdated", "(Lq30/l;)V", "Lq30/d;", "onCardRemoved", "(Lq30/d;)V", "Lq30/m;", "onWalletCardsRefreshed", "(Lq30/m;)V", "Lq30/h;", "onSessionExtended", "(Lq30/h;)V", "", "tag", "severity", "message", "o", "(Ljava/lang/String;ILjava/lang/String;)V", "Lt30/r$c;", "y", "(Ljava/lang/String;ILt30/r$c;)V", "token", "paymentClient", "authToken", "hmac", "hmacVersion", "c1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "x1", "(Lr30/b;)V", "newPrice", "y1", "j1", "X", "i1", "l1", "k1", "(Ljava/lang/String;)V", "O0", "(Ljava/lang/String;)Z", "f1", "m1", "e1", "X0", "addToPayCards", "prepend", "K", "(Lr30/b;ZZ)V", "J0", "w1", "P", "displayCard", "P0", "Q0", "S0", "runValidation", "V", "(Z)V", "N", "A1", "(Lr30/b;Z)V", "zeroAmountExcepted", "D1", "K0", "O", "overrideReadyToPay", "M0", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "f0", "", "ttp", "", "Lcom/disney/wdpro/payments/models/g;", "additionalParams", "z1", "(Lr30/b;Ljava/lang/Long;[Lcom/disney/wdpro/payments/models/g;)V", "Lcom/disney/wdpro/payments/models/a;", "address", "originalAddress", "o1", "(Lcom/disney/wdpro/payments/models/a;Lcom/disney/wdpro/payments/models/a;)V", "c0", "()Ljava/lang/String;", "D0", "Landroidx/lifecycle/r0;", "y0", "()Landroidx/lifecycle/r0;", "C0", "", "B0", "err", "s1", "(Ljava/lang/Throwable;)V", "i0", "p0", "()D", "Lt30/y;", "Lcom/disney/wdpro/payments/models/m;", "x0", "w0", "Lcom/disney/wdpro/payments/models/n;", "A0", "R0", "h1", "z0", "l0", "g0", "F0", "v1", "u1", "n1", "Y0", "T", "Q", "H0", "()Ljava/lang/Double;", "Lv30/c$a;", "b0", "()Lv30/c$a;", "is1405", "hasCreditDecline", "u0", "(ZZ)Ljava/lang/String;", "r0", "v0", "g1", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "showWallet", "Z", "E0", "t1", "calculating", "getCalculating", "setCalculating", "isRetry", "r1", "alertTimeInMs", "D", "a0", "setAlertTimeInMs", "displayExpiredCard", "getDisplayExpiredCard", "p1", "sessionToken", "Ljava/lang/String;", "authzToken", "clientId", "_displayCreditCards", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "displayCreditCards", "Landroidx/lifecycle/m0;", "h0", "()Landroidx/lifecycle/m0;", "_walletCards", "walletCards", "I0", "dvicCard", "k0", "onWalletUpdated", "o0", "onWalletUpdateError", "n0", "onRemoveWalletCardProcessed", "m0", "compactReload", "d0", "compactReloadError", "e0", "_orderTotalRemainingAmount", "orderTotalRemainingAmount", "q0", "_addressList", "addressList", "errorCodeFromBackend", "activeSession", "displayStoredValueCards", "j0", "readyToPay", "sessionError", "sessionTTL", "processError", "remainingAmount", "isLoading", "T0", "Ln30/a;", "displayStyle", "Ln30/a;", "getDisplayStyle", "()Ln30/a;", "q1", "(Ln30/a;)V", "processedCards", "cardCount", "Lv30/c$a;", "payWithCards", "Ljava/util/List;", "payWithCreditCards", "payWithStoredValueCards", "previouslyApprovedSvCards", "listening", "sessionLoaded", "previousOrderAmount", "orderAmount", "isOrderCompleted", "W0", "setOrderCompleted", "firstTimeWalletEdit", "cvvRequired", "b1", "isUserLoggedIn", "CardCount", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPaymentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1408:1\n1#2:1409\n1869#3,2:1410\n774#3:1412\n865#3,2:1413\n1563#3:1415\n1634#3,3:1416\n774#3:1419\n865#3,2:1420\n774#3:1422\n865#3,2:1423\n1563#3:1425\n1634#3,3:1426\n1869#3,2:1429\n774#3:1431\n865#3,2:1432\n774#3:1434\n865#3,2:1435\n774#3:1437\n865#3,2:1438\n774#3:1440\n865#3,2:1441\n774#3:1443\n865#3,2:1444\n774#3:1446\n865#3,2:1447\n774#3:1449\n865#3,2:1450\n774#3:1452\n865#3,2:1453\n774#3:1455\n865#3,2:1456\n774#3:1458\n865#3,2:1459\n774#3:1461\n865#3,2:1462\n1761#3,3:1464\n1761#3,3:1467\n1761#3,3:1470\n1761#3,3:1473\n1563#3:1476\n1634#3,3:1477\n774#3:1480\n865#3,2:1481\n1869#3,2:1483\n1761#3,3:1485\n774#3:1488\n865#3,2:1489\n1563#3:1491\n1634#3,3:1492\n774#3:1495\n865#3,2:1496\n1563#3:1498\n1634#3,3:1499\n295#3,2:1502\n1563#3:1504\n1634#3,3:1505\n1563#3:1508\n1634#3,3:1509\n1761#3,3:1512\n1761#3,3:1515\n774#3:1518\n865#3,2:1519\n1869#3,2:1521\n1869#3,2:1523\n1869#3,2:1525\n1869#3,2:1527\n1869#3,2:1529\n774#3:1531\n865#3,2:1532\n1869#3,2:1534\n1056#3:1536\n1869#3,2:1537\n1869#3,2:1539\n*S KotlinDebug\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel\n*L\n252#1:1410,2\n421#1:1412\n421#1:1413,2\n424#1:1415\n424#1:1416,3\n437#1:1419\n437#1:1420,2\n454#1:1422\n454#1:1423,2\n455#1:1425\n455#1:1426,3\n545#1:1429,2\n565#1:1431\n565#1:1432,2\n566#1:1434\n566#1:1435,2\n586#1:1437\n586#1:1438,2\n592#1:1440\n592#1:1441,2\n620#1:1443\n620#1:1444,2\n628#1:1446\n628#1:1447,2\n638#1:1449\n638#1:1450,2\n663#1:1452\n663#1:1453,2\n666#1:1455\n666#1:1456,2\n669#1:1458\n669#1:1459,2\n682#1:1461\n682#1:1462,2\n738#1:1464,3\n751#1:1467,3\n757#1:1470,3\n763#1:1473,3\n876#1:1476\n876#1:1477,3\n904#1:1480\n904#1:1481,2\n905#1:1483,2\n909#1:1485,3\n934#1:1488\n934#1:1489,2\n936#1:1491\n936#1:1492,3\n1042#1:1495\n1042#1:1496,2\n1090#1:1498\n1090#1:1499,3\n1102#1:1502,2\n1106#1:1504\n1106#1:1505,3\n1108#1:1508\n1108#1:1509,3\n1131#1:1512,3\n1134#1:1515,3\n1150#1:1518\n1150#1:1519,2\n1150#1:1521,2\n1153#1:1523,2\n1165#1:1525,2\n1168#1:1527,2\n1191#1:1529,2\n1214#1:1531\n1214#1:1532,2\n1214#1:1534,2\n1250#1:1536\n1250#1:1537,2\n1302#1:1539,2\n*E\n"})
public final class c extends r1 implements s {

    /* JADX INFO: renamed from: CardCount, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int credit;
    private static int gift;
    private static int rewards;
    private static int svTotal;
    private static int svTotalTypes;
    private static int total;
    private final r0<List<com.disney.wdpro.payments.models.a>> _addressList;
    private final r0<List<DisplayCard>> _displayCreditCards;
    private final r0<Double> _orderTotalRemainingAmount;
    private final r0<List<DisplayCard>> _walletCards;
    private final r0<n> activeSession;
    private final m0<List<com.disney.wdpro.payments.models.a>> addressList;
    private double alertTimeInMs;
    private String authzToken;
    private final StickyEventBus bus;
    private boolean calculating;
    private Companion cardCount;
    private String clientId;
    private final m0<y<Boolean>> compactReload;
    private final m0<y<Throwable>> compactReloadError;
    private boolean cvvRequired;
    private final m0<List<DisplayCard>> displayCreditCards;
    private boolean displayExpiredCard;
    private final r0<List<DisplayCard>> displayStoredValueCards;
    private n30.a displayStyle;
    private final m0<DisplayCard> dvicCard;
    private String errorCodeFromBackend;
    private boolean firstTimeWalletEdit;
    private final r0<Boolean> isLoading;
    private boolean isOrderCompleted;
    private boolean isRetry;
    private boolean listening;
    private final m0<y<Unit>> onRemoveWalletCardProcessed;
    private final m0<y<Throwable>> onWalletUpdateError;
    private final m0<y<Unit>> onWalletUpdated;
    private double orderAmount;
    private final m0<Double> orderTotalRemainingAmount;
    private final List<DisplayCard> payWithCards;
    private List<DisplayCard> payWithCreditCards;
    private List<DisplayCard> payWithStoredValueCards;
    private double previousOrderAmount;
    private List<DisplayCard> previouslyApprovedSvCards;
    private final r0<Throwable> processError;
    private final r0<y<m>> processedCards;
    private final r0<Boolean> readyToPay;
    private final r0<Double> remainingAmount;
    private final r0<Throwable> sessionError;
    private boolean sessionLoaded;
    private final r0<Double> sessionTTL;
    private String sessionToken;
    private boolean showWallet;
    private final m0<List<DisplayCard>> walletCards;

    /* JADX INFO: renamed from: v30.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\n¨\u0006\u001a"}, d2 = {"Lv30/c$a;", "", "<init>", "()V", "", "credit", "I", "a", "()I", "setCredit", "(I)V", "gift", "b", "setGift", "rewards", "c", "setRewards", "svTotal", "d", "setSvTotal", "svTotalTypes", "e", "setSvTotalTypes", "total", "f", "setTotal", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPaymentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1408:1\n1#2:1409\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return c.credit;
        }

        public final int b() {
            return c.gift;
        }

        public final int c() {
            return c.rewards;
        }

        public final int d() {
            return c.svTotal;
        }

        public final int e() {
            return c.svTotalTypes;
        }

        public final int f() {
            return c.total;
        }

        private Companion() {
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel\n*L\n1#1,328:1\n1250#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Boolean.valueOf(!((DisplayCard) t).getTouched()), Boolean.valueOf(!((DisplayCard) t2).getTouched()));
        }
    }

    public static /* synthetic */ void B1(c cVar, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cVar.A1(displayCard, z);
    }

    private final boolean C1(DisplayCard card) {
        t30.e eVar = t30.e.INSTANCE;
        boolean z = true;
        if (!eVar.x().q()) {
            return true;
        }
        l lVarU = card.getDetails().u();
        if (!Intrinsics.areEqual(card.getPhoneCountry(), Locale.US.getCountry()) && !Intrinsics.areEqual(card.getPhoneCountry(), Locale.CANADA.getCountry())) {
            z = false;
        }
        return eVar.D0(lVarU.b(), z);
    }

    public static /* synthetic */ void E1(c cVar, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cVar.D1(displayCard, z);
    }

    private final List<DisplayCard> G0(g30.a type) {
        List list = (List) this.displayStoredValueCards.getValue();
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DisplayCard) obj).getDetails().e() == type) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void L(c cVar, DisplayCard displayCard, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        cVar.K(displayCard, z, z2);
    }

    private final void M(double amount) {
        DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull(this.payWithCreditCards);
        if (displayCard != null) {
            displayCard.getDetails().g(Double.valueOf(amount));
        }
    }

    public static /* synthetic */ void N0(c cVar, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cVar.M0(displayCard, z);
    }

    private final void R(double delta) {
        Double dValueOf;
        DisplayCard displayCard;
        double dC = 0.0d;
        Double dValueOf2 = Double.valueOf(0.0d);
        if (!this.payWithStoredValueCards.isEmpty()) {
            List list = (List) this.displayCreditCards.getValue();
            if (list != null && (displayCard = (DisplayCard) CollectionsKt.firstOrNull(list)) != null) {
                delta = k.c(delta + displayCard.getAppliedAmount(), 2);
                displayCard.t(0.0d);
            }
            List<DisplayCard> list2 = this.payWithStoredValueCards;
            ArrayList<DisplayCard> arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!((DisplayCard) obj).getWasRemoved()) {
                    arrayList.add(obj);
                }
            }
            for (DisplayCard displayCard2 : arrayList) {
                double dC2 = k.c(delta + displayCard2.getAppliedAmount(), 2);
                com.disney.wdpro.payments.models.c details = displayCard2.getDetails();
                if (displayCard2.getAppliedAmount() > displayCard2.getBalance() || (displayCard2.getBalance() < dC2 && displayCard2.getAppliedAmount() < dC2)) {
                    displayCard2.t(displayCard2.getBalance());
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                } else {
                    displayCard2.t(dC2);
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                }
                details.g(dValueOf);
                delta = dC2 - displayCard2.getAppliedAmount();
                dC += k.c(displayCard2.getAppliedAmount(), 2);
            }
        }
        r0<Double> r0Var = this.remainingAmount;
        double d = this.orderAmount;
        if (dC != d) {
            if (dC > d) {
                S(k.c(dC - d, 2));
            } else {
                dValueOf2 = Double.valueOf(k.c(d - dC, 2));
            }
        }
        r0Var.setValue(dValueOf2);
        W(this, false, 1, null);
    }

    private final void S(double delta) {
        Double dValueOf;
        double d = 0.0d;
        Double dValueOf2 = Double.valueOf(0.0d);
        double dC = k.c(0.0d - delta, 2);
        List listEmptyList = (List) this.displayCreditCards.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (!this.payWithStoredValueCards.isEmpty()) {
            List<DisplayCard> list = this.payWithStoredValueCards;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((DisplayCard) obj).getWasRemoved()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            double dC2 = 0.0d;
            while (it.hasNext()) {
                dC2 = k.c(dC2 + ((DisplayCard) it.next()).getAppliedAmount(), 2);
            }
            for (DisplayCard displayCard : CollectionsKt.asReversed(listEmptyList)) {
                double appliedAmount = displayCard.getAppliedAmount();
                if (dC >= displayCard.getAppliedAmount()) {
                    displayCard.getDetails().g(dValueOf2);
                    displayCard.t(d);
                } else {
                    displayCard.getDetails().g(Double.valueOf(k.c(displayCard.getAppliedAmount() - dC, 2)));
                    displayCard.t(k.c(displayCard.getAppliedAmount() - dC, 2));
                }
                dC = k.c(dC - k.c(appliedAmount - displayCard.getAppliedAmount(), 2), 2);
                d = 0.0d;
            }
            Iterator it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                dC2 = k.c(dC2 + ((DisplayCard) it2.next()).getAppliedAmount(), 2);
            }
            for (DisplayCard displayCard2 : CollectionsKt.asReversedMutable(this.payWithStoredValueCards)) {
                double dC3 = k.c(displayCard2.getAppliedAmount() - dC, 2);
                double appliedAmount2 = displayCard2.getAppliedAmount();
                com.disney.wdpro.payments.models.c details = displayCard2.getDetails();
                if (k.b(Double.valueOf(dC3))) {
                    displayCard2.t(0.0d);
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                } else if (displayCard2.getAppliedAmount() > displayCard2.getBalance() || (displayCard2.getBalance() < dC3 && displayCard2.getAppliedAmount() < dC3)) {
                    displayCard2.t(displayCard2.getBalance());
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                } else {
                    displayCard2.t(dC3);
                    dValueOf = Double.valueOf(displayCard2.getAppliedAmount());
                }
                details.g(dValueOf);
                dC = k.c(k.c(dC - appliedAmount2, 2) + displayCard2.getAppliedAmount(), 2);
            }
            double appliedAmount3 = 0.0d;
            Iterator<T> it3 = this.payWithStoredValueCards.iterator();
            while (it3.hasNext()) {
                appliedAmount3 += ((DisplayCard) it3.next()).getAppliedAmount();
            }
            d = appliedAmount3;
        }
        r0<Double> r0Var = this.remainingAmount;
        double d2 = this.orderAmount;
        if (d != d2 && d <= d2) {
            dValueOf2 = Double.valueOf(k.c(d2 - d, 2));
        }
        r0Var.setValue(dValueOf2);
        W(this, false, 1, null);
    }

    private final BasicCardDetails U(DisplayCard display) {
        String displayNumber = display.getDisplayNumber();
        l lVarU = display.getDetails().u();
        com.disney.wdpro.payments.models.a aVarL = display.getDetails().l();
        String strQ = display.getDetails().q();
        g30.a aVarE = display.getDetails().e();
        Intrinsics.checkNotNullExpressionValue(aVarE, "getType(...)");
        g30.b issuer = display.getIssuer();
        double balance = display.getBalance();
        double appliedAmount = display.getAppliedAmount();
        String strN = display.getDetails().n();
        if (strN == null) {
            g30.b issuer2 = display.getIssuer();
            strN = issuer2 != null ? issuer2.name() : null;
            if (strN == null) {
                strN = "";
            }
        }
        return new BasicCardDetails(displayNumber, "", lVarU, aVarL, strQ, aVarE, issuer, balance, appliedAmount, strN, display.getDetails().C());
    }

    private final boolean U0(int CcNum, int GcNum, int RcNum, boolean ccDecline) {
        if (CcNum != 0) {
            return (GcNum > 1 || RcNum > 1) && ccDecline;
        }
        return false;
    }

    private final boolean V0(int CcNum, int GcNum, int RcNum, boolean ccDecline) {
        if (CcNum != 0) {
            return (GcNum > 1 || RcNum > 1) && !ccDecline;
        }
        return false;
    }

    public static /* synthetic */ void W(c cVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        cVar.V(z);
    }

    private final boolean Y() {
        List<DisplayCard> list = this.payWithStoredValueCards;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((DisplayCard) it.next()).getIssuer() == g30.b.GC) {
                    return !k.b((Double) this.remainingAmount.getValue()) || t30.e.INSTANCE.x().l();
                }
            }
        }
        List<DisplayCard> list2 = this.payWithStoredValueCards;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((DisplayCard) it2.next()).getIssuer() == g30.b.SV) {
                    if (!k.b((Double) this.remainingAmount.getValue()) || t30.e.INSTANCE.x().p()) {
                        break;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean Z0(int CcNum, int GcNum, int RcNum) {
        return CcNum != 0 && GcNum == 0 && RcNum == 0;
    }

    private final boolean a1(int CcNum, int GcNum, int RcNum) {
        if (CcNum == 0) {
            return GcNum > 1 || RcNum > 1;
        }
        return false;
    }

    private final void d1() {
        List list = (List) this.displayCreditCards.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                P((DisplayCard) it.next());
            }
        }
    }

    public final r0<n> A0() {
        return this.activeSession;
    }

    public final void A1(DisplayCard card, boolean prepend) {
        Intrinsics.checkNotNullParameter(card, "card");
        t30.e eVar = t30.e.INSTANCE;
        boolean zF0 = eVar.F0(card.getDetails().x(), card.getIssuer());
        boolean z = !eVar.x().q() || C1(card);
        boolean zO0 = eVar.o0(card.getDetails().l());
        if ((!(zF0 && z) && this.cvvRequired && ((!card.getIsCardOnFile() || eVar.x().v()) && !j.i(card))) || t30.d.v(card) || !zO0) {
            K0(card);
        } else {
            t30.d.a(card, this.payWithCreditCards, prepend);
            X0();
        }
    }

    public final r0<Throwable> B0() {
        return this.sessionError;
    }

    public final r0<Double> C0() {
        return this.sessionTTL;
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final void D1(DisplayCard card, boolean zeroAmountExcepted) {
        Intrinsics.checkNotNullParameter(card, "card");
        if (!t30.e.INSTANCE.T(card, zeroAmountExcepted)) {
            M0(card, true);
        } else {
            t30.d.b(card, this.payWithStoredValueCards, false, 4, null);
            X0();
        }
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public final boolean getShowWallet() {
        return this.showWallet;
    }

    public final List<DisplayCard> F0() {
        List<DisplayCard> list = (List) this.displayStoredValueCards.getValue();
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final Double H0() {
        Iterator<T> it = this.payWithStoredValueCards.iterator();
        double appliedAmount = 0.0d;
        while (it.hasNext()) {
            appliedAmount += ((DisplayCard) it.next()).getAppliedAmount();
        }
        return Double.valueOf(appliedAmount);
    }

    public final m0<List<DisplayCard>> I0() {
        return this.walletCards;
    }

    public final boolean J0() {
        Collection collection = (Collection) this._displayCreditCards.getValue();
        return !(collection == null || collection.isEmpty());
    }

    public final void K(DisplayCard card, boolean addToPayCards, boolean prepend) {
        List arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List list = (List) this._displayCreditCards.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
            arrayList = new ArrayList();
        }
        t30.d.a(card, arrayList, prepend);
        this._displayCreditCards.setValue(CollectionsKt.toList(arrayList));
        if (addToPayCards) {
            A1(card, prepend);
        }
        X0();
    }

    public final void K0(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.payWithCreditCards.remove(card);
        if (Intrinsics.areEqual(this.readyToPay.getValue(), Boolean.TRUE)) {
            X0();
        }
    }

    public final void M0(DisplayCard card, boolean overrideReadyToPay) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.payWithStoredValueCards.remove(card);
        if (Intrinsics.areEqual(this.readyToPay.getValue(), Boolean.TRUE) || overrideReadyToPay) {
            X0();
        }
    }

    public final void N(DisplayCard card) {
        List arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List list = (List) this.displayStoredValueCards.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
            arrayList = new ArrayList();
        }
        t30.d.b(card, arrayList, false, 4, null);
        this.displayStoredValueCards.setValue(CollectionsKt.toList(arrayList));
        t30.d.b(card, this.payWithStoredValueCards, false, 4, null);
        X0();
    }

    public final void O(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        t30.d.b(card, this.previouslyApprovedSvCards, false, 4, null);
    }

    public final boolean O0(String token) {
        List list;
        List mutableList;
        Intrinsics.checkNotNullParameter(token, "token");
        return token.length() > 0 && (list = (List) i0().getValue()) != null && (mutableList = CollectionsKt.toMutableList(list)) != null && t30.d.t(mutableList, token);
    }

    public final void P(DisplayCard card) {
        List arrayList;
        Intrinsics.checkNotNullParameter(card, "card");
        List list = (List) this._walletCards.getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList(list)) == null) {
            arrayList = new ArrayList();
        }
        t30.d.a(card, arrayList, true);
        this._walletCards.setValue(CollectionsKt.toList(arrayList));
    }

    public final boolean P0(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        List list = (List) this.displayStoredValueCards.getValue();
        if (list != null) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().o(), displayCard.getDetails().o())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void Q() {
        double dC;
        Double dValueOf;
        double appliedAmount;
        com.disney.wdpro.payments.models.c details;
        Double dValueOf2 = Double.valueOf(0.0d);
        if (this.payWithStoredValueCards.isEmpty()) {
            dC = 0.0d;
        } else {
            dC = 0.0d;
            for (DisplayCard displayCard : CollectionsKt.sortedWith(this.payWithStoredValueCards, new b())) {
                List list = (List) this.displayStoredValueCards.getValue();
                DisplayCard displayCard2 = null;
                Object obj = null;
                if (list != null) {
                    for (Object obj2 : list) {
                        if (Intrinsics.areEqual(((DisplayCard) obj2).getDetails().o(), displayCard.getDetails().o())) {
                            obj = obj2;
                            break;
                        }
                    }
                    displayCard2 = (DisplayCard) obj;
                }
                double dC2 = k.c(this.orderAmount - dC, 2);
                com.disney.wdpro.payments.models.c details2 = displayCard.getDetails();
                if (k.b(Double.valueOf(dC2))) {
                    displayCard.t(0.0d);
                    displayCard.u(false);
                    this.payWithStoredValueCards.remove(displayCard);
                    dValueOf = Double.valueOf(displayCard.getAppliedAmount());
                } else if (!displayCard.getApplyAmount() || (!k.b(Double.valueOf(displayCard.getAppliedAmount())) && displayCard.getTouched())) {
                    dValueOf = Double.valueOf(displayCard.getAppliedAmount());
                } else {
                    if (displayCard.getBalance() >= dC2) {
                        displayCard.t(dC2);
                        appliedAmount = displayCard.getAppliedAmount();
                    } else {
                        displayCard.t(displayCard.getBalance());
                        appliedAmount = displayCard.getAppliedAmount();
                    }
                    dValueOf = Double.valueOf(appliedAmount);
                }
                details2.g(dValueOf);
                if (displayCard2 != null && (details = displayCard2.getDetails()) != null) {
                    details.g(Double.valueOf(displayCard.getAppliedAmount()));
                }
                if (displayCard2 != null) {
                    displayCard2.t(displayCard.getAppliedAmount());
                }
                dC += k.c(displayCard.getAppliedAmount(), 2);
            }
        }
        r0<Double> r0Var = this.remainingAmount;
        double d = this.orderAmount;
        if (dC == d) {
            M(0.0d);
        } else if (dC > d) {
            S(k.c(dC - d, 2));
            M(0.0d);
        } else {
            M(k.c(d - dC, 2));
            dValueOf2 = Double.valueOf(k.c(this.orderAmount - dC, 2));
        }
        r0Var.setValue(dValueOf2);
    }

    public final boolean Q0(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        List list = (List) this._walletCards.getValue();
        if (list != null) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().o(), displayCard.getDetails().o())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public final boolean getCvvRequired() {
        return this.cvvRequired;
    }

    public final boolean S0() {
        List list = (List) this._walletCards.getValue();
        if (list != null) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((DisplayCard) it.next()).getDetails().e() == g30.a.REWARDS_CARD) {
                    return true;
                }
            }
        }
        return false;
    }

    public final List<BasicCardDetails> T() {
        Object next;
        List listEmptyList = CollectionsKt.emptyList();
        List<DisplayCard> list = this.payWithCreditCards;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DisplayCard displayCard : list) {
            String displayNumber = displayCard.getDisplayNumber();
            String strP = displayCard.getDetails().p();
            l lVarU = displayCard.getDetails().u();
            com.disney.wdpro.payments.models.a aVarL = displayCard.getDetails().l();
            String strQ = displayCard.getDetails().q();
            g30.a aVarE = displayCard.getDetails().e();
            Intrinsics.checkNotNullExpressionValue(aVarE, "getType(...)");
            g30.b issuer = displayCard.getIssuer();
            Double d = (Double) this.remainingAmount.getValue();
            double dDoubleValue = d != null ? d.doubleValue() : displayCard.getAppliedAmount();
            String strN = displayCard.getDetails().n();
            if (strN == null) {
                strN = "";
            }
            arrayList.add(new BasicCardDetails(displayNumber, strP, lVarU, aVarL, strQ, aVarE, issuer, 0.0d, dDoubleValue, strN, displayCard.getDetails().C(), 128, null));
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Y());
        BasicCardDetails basicCardDetails = (BasicCardDetails) next;
        if (basicCardDetails != null) {
            listEmptyList = CollectionsKt.listOf(basicCardDetails);
        }
        List list2 = listEmptyList;
        List<DisplayCard> list3 = this.previouslyApprovedSvCards;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(U((DisplayCard) it2.next()));
        }
        List listPlus = CollectionsKt.plus(list2, arrayList2);
        List<DisplayCard> list4 = this.payWithStoredValueCards;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(U((DisplayCard) it3.next()));
        }
        return CollectionsKt.plus(listPlus, arrayList3);
    }

    public final r0<Boolean> T0() {
        return this.isLoading;
    }

    public final void V(boolean runValidation) {
        DisplayCard displayCard;
        List list = (List) this.displayCreditCards.getValue();
        if (list == null || (displayCard = (DisplayCard) CollectionsKt.firstOrNull(list)) == null) {
            Double d = (Double) this.remainingAmount.getValue();
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                if (runValidation) {
                    this._orderTotalRemainingAmount.setValue(Double.valueOf(dDoubleValue));
                }
            }
        } else {
            Double d2 = (Double) this.remainingAmount.getValue();
            displayCard.t(d2 != null ? d2.doubleValue() : 0.0d);
            if (runValidation) {
                this._orderTotalRemainingAmount.setValue(Double.valueOf(0.0d));
            }
        }
        if (runValidation) {
            X0();
        }
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final boolean getIsOrderCompleted() {
        return this.isOrderCompleted;
    }

    public final void X() {
        this.payWithCreditCards.clear();
        this._walletCards.setValue(CollectionsKt.emptyList());
        this._displayCreditCards.setValue(CollectionsKt.emptyList());
        X0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    public final void X0() {
        Object next;
        if (this.calculating) {
            return;
        }
        boolean z = true;
        this.calculating = true;
        Q();
        Iterator<T> it = this.payWithStoredValueCards.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DisplayCard) next).getIssuer() != g30.b.SV);
        DisplayCard displayCard = (DisplayCard) next;
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DisplayCard) obj).getIssuer() == g30.b.GC) {
                arrayList.add(obj);
            }
        }
        r0<Boolean> r0Var = this.readyToPay;
        if (Intrinsics.areEqual((Double) this.remainingAmount.getValue(), 0.0d) && !this.payWithStoredValueCards.isEmpty()) {
            t30.e eVar = t30.e.INSTANCE;
            if (((!eVar.x().p() || displayCard == null || !t30.e.U(eVar, displayCard, false, 2, null) || this.payWithCreditCards.isEmpty()) && ((eVar.x().p() && displayCard != null) || !t30.e.U(eVar, displayCard, false, 2, null))) || ((!eVar.x().l() || arrayList.isEmpty() || !eVar.V(arrayList) || this.payWithCreditCards.isEmpty()) && ((eVar.x().l() && !arrayList.isEmpty()) || !eVar.V(arrayList)))) {
                if (this.payWithCreditCards.isEmpty()) {
                    z = false;
                }
            }
        } else if (this.payWithCreditCards.isEmpty()) {
            z = false;
        }
        r0Var.setValue(Boolean.valueOf(z));
        this.calculating = false;
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final boolean getSessionLoaded() {
        return this.sessionLoaded;
    }

    public final m0<List<com.disney.wdpro.payments.models.a>> Z() {
        return this.addressList;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final double getAlertTimeInMs() {
        return this.alertTimeInMs;
    }

    public final Companion b0() {
        Companion companion = this.cardCount;
        if (companion != null) {
            return companion;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardCount");
        return null;
    }

    public final boolean b1() {
        h hVarD;
        String strH;
        n nVar = (n) this.activeSession.getValue();
        return (nVar == null || (hVarD = nVar.d()) == null || (strH = hVarD.h()) == null || strH.length() <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    public final void c1(String token, String paymentClient, String authToken, String hmac, String hmacVersion) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
        this.authzToken = authToken;
        t30.e.INSTANCE.f0(authToken);
        this.clientId = paymentClient;
        this.sessionToken = token;
        if (this.activeSession.getValue() != null) {
            n nVar = (n) this.activeSession.getValue();
            if (Intrinsics.areEqual(nVar != null ? nVar.getId() : null, token)) {
                this.sessionLoaded = true;
                return;
            }
        }
        this.sessionLoaded = false;
        j1();
        l1();
        this.sessionError.setValue((Object) null);
        this.processError.setValue((Object) null);
        this.isOrderCompleted = false;
        this.isLoading.setValue(Boolean.TRUE);
        throw null;
    }

    public final m0<y<Boolean>> d0() {
        return this.compactReload;
    }

    public final m0<y<Throwable>> e0() {
        return this.compactReloadError;
    }

    public final void e1() {
        h hVarD;
        n nVar = (n) this.activeSession.getValue();
        if (nVar == null || (hVarD = nVar.d()) == null || hVarD.h() == null) {
            return;
        }
        this.isLoading.setValue(Boolean.TRUE);
        t30.e.INSTANCE.x().y();
        throw null;
    }

    public final List<com.disney.wdpro.support.international_phone_numbers.e> f0() {
        com.disney.wdpro.payments.models.e eVarA;
        n nVar = (n) this.activeSession.getValue();
        if (nVar != null && (eVarA = nVar.a()) != null) {
            eVarA.a();
        }
        return CollectionsKt.emptyList();
    }

    public final void f1(String token) {
        h hVarD;
        Intrinsics.checkNotNullParameter(token, "token");
        n nVar = (n) this.activeSession.getValue();
        if (nVar == null || (hVarD = nVar.d()) == null || hVarD.h() == null) {
            return;
        }
        t30.e eVar = t30.e.INSTANCE;
        eVar.k();
        eVar.x().y();
        throw null;
    }

    public final List<DisplayCard> g0() {
        List<DisplayCard> list = (List) this._displayCreditCards.getValue();
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final void g1() {
        this.isLoading.setValue(Boolean.TRUE);
        t30.e.INSTANCE.k();
        throw null;
    }

    public final m0<List<DisplayCard>> h0() {
        return this.displayCreditCards;
    }

    public final r0<Double> h1() {
        return this.remainingAmount;
    }

    public final r0<List<DisplayCard>> i0() {
        return this.displayStoredValueCards;
    }

    public final void i1() {
        ArrayList arrayList;
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((DisplayCard) obj).getIssuer() != g30.b.SV) {
                arrayList2.add(obj);
            }
        }
        this.payWithStoredValueCards = CollectionsKt.toMutableList(arrayList2);
        r0<List<DisplayCard>> r0Var = this.displayStoredValueCards;
        List list2 = (List) r0Var.getValue();
        if (list2 != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (((DisplayCard) obj2).getIssuer() != g30.b.SV) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        r0Var.setValue(arrayList);
        X0();
    }

    public final r0<List<DisplayCard>> j0() {
        return this.displayStoredValueCards;
    }

    public final void j1() {
        d1();
        this.payWithCreditCards.clear();
        this._displayCreditCards.setValue(CollectionsKt.emptyList());
        X0();
    }

    public final m0<DisplayCard> k0() {
        return this.dvicCard;
    }

    public final void k1(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        List<DisplayCard> list = this.payWithStoredValueCards;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().o(), token)) {
                arrayList.add(obj);
            }
        }
        this.payWithStoredValueCards = CollectionsKt.toMutableList(arrayList);
        List list2 = (List) this.displayStoredValueCards.getValue();
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (!Intrinsics.areEqual(((DisplayCard) obj2).getDetails().o(), token)) {
                    arrayList2.add(obj2);
                }
            }
            this.displayStoredValueCards.setValue(arrayList2);
        }
        X0();
    }

    public final List<DisplayCard> l0() {
        return G0(g30.a.GIFT_CARD);
    }

    public final void l1() {
        this.payWithStoredValueCards.clear();
        this.displayStoredValueCards.setValue(CollectionsKt.emptyList());
        X0();
    }

    public final m0<y<Unit>> m0() {
        return this.onRemoveWalletCardProcessed;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    public final void m1(String token) {
        List list;
        Intrinsics.checkNotNullParameter(token, "token");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List list2 = (List) this._walletCards.getValue();
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().o(), token)) {
                    arrayList.add(obj);
                }
            }
            objectRef.element = arrayList;
            this._walletCards.postValue(CollectionsKt.toMutableList(arrayList));
        } else {
            objectRef.element = CollectionsKt.emptyList();
        }
        List list3 = (List) this._displayCreditCards.getValue();
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!Intrinsics.areEqual(((DisplayCard) obj2).getDetails().o(), token)) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                Object obj3 = objectRef.element;
                List list4 = null;
                if (obj3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filteredWalletList");
                    list = null;
                } else {
                    list = (List) obj3;
                }
                if (list.isEmpty()) {
                    this._displayCreditCards.postValue(arrayList2);
                } else {
                    r0<List<DisplayCard>> r0Var = this._displayCreditCards;
                    Object obj4 = objectRef.element;
                    if (obj4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filteredWalletList");
                    } else {
                        list4 = (List) obj4;
                    }
                    r0Var.postValue(CollectionsKt.listOf(CollectionsKt.first(list4)));
                }
            } else {
                this._displayCreditCards.postValue(arrayList2);
            }
        }
        List<DisplayCard> list5 = this.payWithCreditCards;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : list5) {
            if (!Intrinsics.areEqual(((DisplayCard) obj5).getDetails().o(), token)) {
                arrayList3.add(obj5);
            }
        }
        this.payWithCreditCards = CollectionsKt.toMutableList(arrayList3);
        X0();
    }

    public final m0<y<Throwable>> n0() {
        return this.onWalletUpdateError;
    }

    public final void n1() {
        if (this.listening) {
            return;
        }
        this.bus.register(this);
        this.listening = true;
    }

    @Override // t30.s
    public void o(String tag, int severity, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        throw null;
    }

    public final m0<y<Unit>> o0() {
        return this.onWalletUpdated;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public final void o1(com.disney.wdpro.payments.models.a address, com.disney.wdpro.payments.models.a originalAddress) {
        List arrayList;
        Intrinsics.checkNotNullParameter(address, "address");
        if (b1()) {
            List list = (List) this._addressList.getValue();
            if (list != null) {
                arrayList = CollectionsKt.toMutableList(list);
                if (originalAddress != null) {
                    arrayList.remove(originalAddress);
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
            } else {
                arrayList = new ArrayList();
            }
            arrayList.add(address);
            this._addressList.setValue(CollectionsKt.toList(arrayList));
        }
    }

    @Subscribe
    public final void onCardRemoved(q30.d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe
    public final void onCardsUpdated(q30.l event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe
    public final void onPaymentDone(q30.g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe
    public final void onPreviewLoaded(q30.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe
    public final void onSessionExtended(q30.h event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe
    public final void onSessionLoaded(q30.e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe
    public final void onWalletCardsRefreshed(q30.m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final double getOrderAmount() {
        return this.orderAmount;
    }

    public final void p1(boolean z) {
        this.displayExpiredCard = z;
    }

    public final m0<Double> q0() {
        return this.orderTotalRemainingAmount;
    }

    public final void q1(n30.a aVar) {
        this.displayStyle = aVar;
    }

    public final List<DisplayCard> r0() {
        return this.payWithCards;
    }

    public final void r1(boolean z) {
        this.isRetry = z;
    }

    public final List<DisplayCard> s0() {
        return this.payWithCreditCards;
    }

    public final void s1(Throwable err) {
        Intrinsics.checkNotNullParameter(err, "err");
        this.sessionError.setValue(err);
    }

    public final List<DisplayCard> t0() {
        return this.payWithStoredValueCards;
    }

    public final void t1(boolean z) {
        this.showWallet = z;
    }

    public final String u0(boolean is1405, boolean hasCreditDecline) {
        if (is1405) {
            return "1405";
        }
        List list = (List) this._displayCreditCards.getValue();
        int size = list != null ? list.size() : 0;
        int iF = j.f((List) this.displayStoredValueCards.getValue(), g30.b.GC);
        int iF2 = j.f((List) this.displayStoredValueCards.getValue(), g30.b.SV);
        if (a1(size, iF, iF2)) {
            return "1401";
        }
        if (Z0(size, iF, iF2)) {
            return "1402";
        }
        if (V0(size, iF, iF2, hasCreditDecline)) {
            return "1403";
        }
        if (U0(size, iF, iF2, hasCreditDecline)) {
            return "1404";
        }
        return null;
    }

    public final boolean u1() {
        Collection collection;
        return (!b1() || (collection = (Collection) this.walletCards.getValue()) == null || collection.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    public final boolean v1() {
        Collection collection;
        List list;
        return (!b1() || (collection = (Collection) this.walletCards.getValue()) == null || collection.isEmpty() || (list = (List) this.displayStoredValueCards.getValue()) == null || list.size() != 0) ? false : true;
    }

    public final r0<Throwable> w0() {
        return this.processError;
    }

    public final boolean w1() {
        List list;
        List list2 = (List) this._walletCards.getValue();
        if (!b1() || (list = list2) == null || list.isEmpty()) {
            return false;
        }
        List<DisplayCard> list3 = list2;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return false;
        }
        for (DisplayCard displayCard : list3) {
            if (displayCard.getDetails().e() == g30.a.CREDIT_CARD || j.h(displayCard.getDetails())) {
                return true;
            }
        }
        return false;
    }

    public final r0<y<m>> x0() {
        return this.processedCards;
    }

    public final void x1(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strO = card.getDetails().o();
        Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
        linkedHashMap.put("cardToken", strO);
        Map<String, String> mapC = card.getDetails().c();
        Intrinsics.checkNotNullExpressionValue(mapC, "getConfirmation(...)");
        linkedHashMap.put("confirmation", mapC);
        linkedHashMap.put("issuer", String.valueOf(card.getIssuer()));
        g30.a aVarE = card.getDetails().e();
        Intrinsics.checkNotNullExpressionValue(aVarE, "getType(...)");
        linkedHashMap.put("type", aVarE);
        Double dB = card.getDetails().b();
        Intrinsics.checkNotNullExpressionValue(dB, "getAmount(...)");
        linkedHashMap.put("amount", dB);
        CollectionsKt.listOf(linkedHashMap);
        this.isLoading.setValue(Boolean.TRUE);
        throw null;
    }

    @Override // t30.s
    public void y(String tag, int severity, r.DpayLogMessage message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        throw null;
    }

    public final r0<Boolean> y0() {
        return this.readyToPay;
    }

    public final void y1(double newPrice) {
        double dC = k.c(newPrice - this.orderAmount, 2);
        if (dC == 0.0d) {
            return;
        }
        this.previousOrderAmount = this.orderAmount;
        this.orderAmount = newPrice;
        if (k.b(Double.valueOf(dC))) {
            S(dC);
        } else {
            R(dC);
        }
    }

    public final List<DisplayCard> z0() {
        return G0(g30.a.REWARDS_CARD);
    }

    public final void z1(DisplayCard card, Long ttp, com.disney.wdpro.payments.models.g... additionalParams) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        Object value = this.isLoading.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        this.isLoading.setValue(bool);
        if (this.firstTimeWalletEdit) {
            t30.e eVar = t30.e.INSTANCE;
            eVar.k();
            eVar.n();
            CollectionsKt.listOf(card);
            throw null;
        }
        t30.e eVar2 = t30.e.INSTANCE;
        eVar2.k();
        eVar2.n();
        CollectionsKt.listOf(card);
        throw null;
    }
}
