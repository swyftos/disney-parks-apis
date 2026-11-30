package t30;

import android.content.Context;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.microblink.blinkcard.MicroblinkSDK;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.r0;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\bJ\u0017\u0010\u001e\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\bJ\u0017\u0010\u001f\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010 \u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010\bJ\u0017\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\bJ\u0017\u0010#\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b.\u0010\bJ\u0015\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b/\u0010\bJ\u0015\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\bJ\u0015\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020*¢\u0006\u0004\b2\u0010-J\u0015\u00103\u001a\u00020\u00062\u0006\u00101\u001a\u00020*¢\u0006\u0004\b3\u0010-J\u0015\u00104\u001a\u00020\u00062\u0006\u00101\u001a\u00020*¢\u0006\u0004\b4\u0010-J\u0015\u00105\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\bJ\u0017\u00106\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b9\u0010\bJ\u001d\u0010<\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0004¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00062\b\u0010>\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b?\u0010\bJ\u001f\u0010B\u001a\u00020\u00062\b\u0010@\u001a\u0004\u0018\u00010\u00042\u0006\u0010A\u001a\u00020\u0006¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u00020\u00062\b\u0010D\u001a\u0004\u0018\u00010\u00042\b\u0010E\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bF\u0010=J\u0017\u0010H\u001a\u00020\u00062\b\u0010G\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bH\u0010\bJ\u0017\u0010I\u001a\u00020\u00062\b\u0010G\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bI\u0010\bJ\u0015\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0004¢\u0006\u0004\bK\u0010\bJ\u0015\u0010M\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u0004¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020P2\b\u0010O\u001a\u0004\u0018\u00010&¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u0004¢\u0006\u0004\bS\u0010NJ\u0015\u0010T\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u0004¢\u0006\u0004\bT\u0010NJ\u0015\u0010U\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u0004¢\u0006\u0004\bU\u0010NJ\u001f\u0010X\u001a\u0004\u0018\u00010\u00042\u0006\u0010V\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u0004¢\u0006\u0004\bX\u0010YJ!\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040Z2\u0006\u0010W\u001a\u00020\u0004¢\u0006\u0004\b[\u0010\\J\r\u0010]\u001a\u00020P¢\u0006\u0004\b]\u0010^J\u001f\u0010a\u001a\u0004\u0018\u00010\u00042\u0006\u0010_\u001a\u00020\u00042\u0006\u0010`\u001a\u00020\u0004¢\u0006\u0004\ba\u0010YJ\r\u0010c\u001a\u00020b¢\u0006\u0004\bc\u0010dJ\u001f\u0010g\u001a\u00020\u00062\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010eH\u0000¢\u0006\u0004\bg\u0010hJ#\u0010j\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010i\u001a\u00020\u0006H\u0000¢\u0006\u0004\bj\u0010kJ\u001d\u0010p\u001a\u00020\u00062\u0006\u0010m\u001a\u00020l2\u0006\u0010o\u001a\u00020n¢\u0006\u0004\bp\u0010qJ\u0019\u0010s\u001a\u00020\t*\u00020n2\u0006\u0010r\u001a\u00020\u0004¢\u0006\u0004\bs\u0010tJ\u0019\u0010w\u001a\u00020\t*\u00020n2\u0006\u0010v\u001a\u00020u¢\u0006\u0004\bw\u0010xJe\u0010\u0083\u0001\u001a\u00020\t2\u0006\u0010z\u001a\u00020y2\u0006\u0010{\u001a\u00020\u00042+\u0010\u0081\u0001\u001a&\u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020~0}¢\u0006\r\b\u007f\u0012\t\b\u001c\u0012\u0005\b\b(\u0080\u0001\u0012\u0004\u0012\u00020\t0|2\u0013\u0010\u0082\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00020~0}\"\u00020~H\u0086@¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0017\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010e¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001R(\u0010\u0088\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0088\u0001\u0010\u0010\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R)\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0005\b\u008f\u0001\u0010\f\"\u0005\b\u0090\u0001\u0010\u0013R\u001e\u0010\u0091\u0001\u001a\u00020\u00068\u0006X\u0086D¢\u0006\u000f\n\u0005\b\u0091\u0001\u0010\u0010\u001a\u0006\b\u0092\u0001\u0010\u008a\u0001R\u0018\u0010\u0093\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010\u0010R\u0018\u0010\u0094\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010\u0010R\u0019\u0010\u0095\u0001\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R(\u0010\u0097\u0001\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010^\"\u0006\b\u009a\u0001\u0010\u009b\u0001R,\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R,\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R'\u0010ª\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010¬\u0001R\u001d\u0010®\u0001\u001a\u00030\u00ad\u00018\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001d\u0010³\u0001\u001a\u00030²\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R\u001b\u0010·\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010\u008e\u0001R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010\u008e\u0001R\u001b\u0010¸\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u008e\u0001R*\u0010º\u0001\u001a\u00030¹\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R(\u0010À\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bÀ\u0001\u0010\u0010\u001a\u0006\bÁ\u0001\u0010\u008a\u0001\"\u0006\bÂ\u0001\u0010\u008c\u0001R(\u0010Ã\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bÃ\u0001\u0010\u0010\u001a\u0006\bÄ\u0001\u0010\u008a\u0001\"\u0006\bÅ\u0001\u0010\u008c\u0001R(\u0010Æ\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bÆ\u0001\u0010\u0010\u001a\u0006\bÇ\u0001\u0010\u008a\u0001\"\u0006\bÈ\u0001\u0010\u008c\u0001R(\u0010É\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bÉ\u0001\u0010\u0010\u001a\u0006\bÊ\u0001\u0010\u008a\u0001\"\u0006\bË\u0001\u0010\u008c\u0001R*\u0010Í\u0001\u001a\u00030Ì\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R*\u0010Ô\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010Ú\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÚ\u0001\u0010Õ\u0001\u001a\u0006\b\u0098\u0001\u0010×\u0001\"\u0006\bÛ\u0001\u0010Ù\u0001R,\u0010Ý\u0001\u001a\u0005\u0018\u00010Ü\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bÕ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R\u0014\u0010ã\u0001\u001a\u00020\u00068F¢\u0006\b\u001a\u0006\bâ\u0001\u0010\u008a\u0001R\u0014\u0010å\u0001\u001a\u00020\u00068F¢\u0006\b\u001a\u0006\bä\u0001\u0010\u008a\u0001R\u0015\u0010ç\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010\fR\u0015\u0010é\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bè\u0001\u0010\fR\u0015\u0010ë\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bê\u0001\u0010\fR\u0015\u0010í\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bì\u0001\u0010\fR\u0015\u0010ï\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bî\u0001\u0010\fR\u0015\u0010ð\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b»\u0001\u0010\fR\u0015\u0010ò\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bñ\u0001\u0010\fR\u0015\u0010ô\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bó\u0001\u0010\fR\u0015\u0010ö\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010\f¨\u0006÷\u0001"}, d2 = {"Lt30/e;", "", "<init>", "()V", "", "cardNumber", "", "W", "(Ljava/lang/String;)Z", "", "J0", "k", "()Ljava/lang/String;", "n", "K", "Y", "Z", "authToken", "f0", "(Ljava/lang/String;)V", "Lf30/c;", "selectedCountry", "g0", "(Lf30/c;)V", "Lcom/disney/wdpro/payments/models/a;", "address", "g", "(Lcom/disney/wdpro/payments/models/a;)Ljava/lang/String;", "name", "q0", "t0", "s0", "r0", "state", "G0", "o0", "(Lcom/disney/wdpro/payments/models/a;)Z", "securityCode", "Lg30/b;", "issuer", "F0", "(Ljava/lang/String;Lg30/b;)Z", "Lr30/b;", "displayCard", "H0", "(Lr30/b;)Z", "y0", "v0", "I0", "card", "Q", "S", "P", "A0", "z0", "(Lg30/b;)Z", "date", "B0", "month", "year", "x0", "(Ljava/lang/String;Ljava/lang/String;)Z", "expiryDate", "w0", "phone", "isUsOrCan", "D0", "(Ljava/lang/String;Z)Z", "postalCode", "country", "E0", "addressLine", "p0", "C0", "city", "u0", "number", "d", "(Ljava/lang/String;)Ljava/lang/String;", "issuerNameEnum", "", "r", "(Lg30/b;)I", "b", "c", "f", "iconName", "sizeOfIcon", "y", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "m", "(Ljava/lang/String;)Ljava/util/Map;", "z", "()I", "field", "violatedRule", "w", "Lv30/c$a;", "l", "()Lv30/c$a;", "", "cards", "V", "(Ljava/util/List;)Z", "zeroAmountExcepted", "T", "(Lr30/b;Z)Z", "Landroid/content/Context;", "context", "Lt30/s;", "logger", "e", "(Landroid/content/Context;Lt30/s;)Z", "error", "b0", "(Lt30/s;Ljava/lang/String;)V", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer$Result;", "result", "c0", "(Lt30/s;Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer$Result;)V", "Lkotlinx/coroutines/p0;", "lifecycleScope", "sessionToken", "Lkotlin/Function1;", "", "Lcom/disney/wdpro/payments/models/g;", "Lkotlin/ParameterName;", "newParameters", "callBackFunction", "additionalParameters", "a0", "(Lkotlinx/coroutines/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;[Lcom/disney/wdpro/payments/models/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/payments/models/f;", "q", "()Ljava/util/List;", "authTimeout", "i", "()Z", "d0", "(Z)V", "authTimeoutMessage", "Ljava/lang/String;", "j", "e0", "displayOverride", "getDisplayOverride", "clean", "oneClickReady", "cardCountLimits", "Lv30/c$a;", "yearLength", "I", "O", "n0", "(I)V", "Lf30/b;", "contentCopyData", "Lf30/b;", "p", "()Lf30/b;", "setContentCopyData", "(Lf30/b;)V", "Lf30/a;", "addressData", "Lf30/a;", "h", "()Lf30/a;", "setAddressData", "(Lf30/a;)V", "globalData", "Ljava/util/Map;", "Lf30/c;", "Lt30/g;", "clientSettingsHelper", "Lt30/g;", "o", "()Lt30/g;", "Lt30/a0;", "financialSettingsHelper", "Lt30/a0;", "x", "()Lt30/a0;", "walletJwt", "clientId", "", "orderTotal", "D", "getOrderTotal", "()D", "i0", "(D)V", "walletLookupError", "L", "l0", "walletMergeFlowCompleted", "M", "m0", "walletPartialError", "N", "setWalletPartialError", "shouldShowWalletMerge", "G", "j0", "Lt30/r;", "dIdHelper", "Lt30/r;", "s", "()Lt30/r;", "h0", "(Lt30/r;)V", "", "startTime", "J", "getStartTime", "()J", "k0", "(J)V", "ttp", "setTtp", "Lf30/e;", "validatorRules", "Lf30/e;", "()Lf30/e;", "setValidatorRules", "(Lf30/e;)V", "R", "isClean", "F", "shouldShowDeleteConfirmation", "u", "deleteConfirmationTitle", "t", "deleteConfirmationMessage", "B", "saveToProfileLabel", "C", "saveToProfileSubLabel", "A", "saveToProfileDisclaimer", "saveToProfileTnC", "E", "securityCodeLabel", "H", "svSecCodeLabel", "v", "eanLabel", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCardValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardValidator.kt\ncom/disney/wdpro/paymentsui/utils/CardValidator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,547:1\n1#2:548\n456#3:549\n467#3:550\n1188#3,2:551\n468#3,2:553\n1190#3:555\n470#3:556\n2189#3,5:557\n456#3:562\n467#3:563\n1188#3,2:564\n468#3,2:566\n1190#3:568\n470#3:569\n975#3:570\n1046#3,3:571\n434#3:574\n507#3,5:575\n2746#4,3:580\n*S KotlinDebug\n*F\n+ 1 CardValidator.kt\ncom/disney/wdpro/paymentsui/utils/CardValidator\n*L\n240#1:549\n240#1:550\n240#1:551,2\n240#1:553,2\n240#1:555\n240#1:556\n240#1:557,5\n241#1:562\n241#1:563\n241#1:564,2\n241#1:566,2\n241#1:568\n241#1:569\n241#1:570\n241#1:571,3\n307#1:574\n307#1:575,5\n444#1:580,3\n*E\n"})
public final class e {
    private static f30.a addressData;
    private static boolean authTimeout;
    private static String authTimeoutMessage;
    private static String authToken;
    private static v30.c.Companion cardCountLimits;
    private static String clientId;
    private static f30.b contentCopyData;
    public static r dIdHelper;
    private static boolean oneClickReady;
    private static double orderTotal;
    private static f30.c selectedCountry;
    private static boolean shouldShowWalletMerge;
    private static long startTime;
    private static long ttp;
    private static String walletJwt;
    private static boolean walletLookupError;
    private static boolean walletMergeFlowCompleted;
    private static boolean walletPartialError;
    public static final e INSTANCE = new e();
    private static final boolean displayOverride = true;
    private static boolean clean = true;
    private static int yearLength = 4;
    private static Map<String, ? extends Object> globalData = MapsKt.emptyMap();
    private static final g clientSettingsHelper = new g();
    private static final a0 financialSettingsHelper = new a0();

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.b.values().length];
            try {
                iArr[g30.b.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator", f = "CardValidator.kt", i = {0, 0, 0, 0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {520, 521}, m = "provideDeviceInfo", n = {"lifecycleScope", "sessionToken", "callBackFunction", "additionalParameters", "lifecycleScope", "sessionToken", "callBackFunction", "additionalParameters"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.a0(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2", f = "CardValidator.kt", i = {}, l = {511}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2$1", f = "CardValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        @Instrumented
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) throws InterruptedException {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (e.dIdHelper != null) {
                    e eVar = e.INSTANCE;
                    if (!eVar.s().get_sentLogs() && !eVar.s().get_failedToLoad()) {
                        LogInstrumentation.d(p0Var.getClass().getName(), "Thread sleeping waiting for up to " + eVar.x().k() + " seconds");
                        eVar.J0();
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                a aVar = new a(null);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0VarB, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$3", f = "CardValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.disney.wdpro.payments.models.g[] $additionalParameters;
        final /* synthetic */ Function1<com.disney.wdpro.payments.models.g[], Unit> $callBackFunction;
        final /* synthetic */ String $sessionToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super com.disney.wdpro.payments.models.g[], Unit> function1, String str, com.disney.wdpro.payments.models.g[] gVarArr, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$callBackFunction = function1;
            this.$sessionToken = str;
            this.$additionalParameters = gVarArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$callBackFunction, this.$sessionToken, this.$additionalParameters, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0036  */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (e.dIdHelper != null) {
                e eVar = e.INSTANCE;
                if (!eVar.s().get_sentLogs() || eVar.s().get_failedToLoad()) {
                    this.$callBackFunction.invoke(this.$additionalParameters);
                } else {
                    this.$callBackFunction.invoke(eVar.s().i(this.$sessionToken, this.$additionalParameters));
                }
            } else {
                this.$callBackFunction.invoke(this.$additionalParameters);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0() throws InterruptedException {
        for (long j = 0; Intrinsics.compare(j, financialSettingsHelper.k()) == -1 && !s().get_sentLogs(); j += (long) 200) {
            Thread.sleep(200L);
        }
    }

    public static /* synthetic */ boolean U(e eVar, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return eVar.T(displayCard, z);
    }

    private final boolean W(String cardNumber) throws IOException {
        String string = StringsKt.reversed(cardNumber).toString();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < string.length()) {
            char cCharAt = string.charAt(i);
            int i3 = i2 + 1;
            if (i2 % 2 == 0) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        String string2 = sb.toString();
        int iCharAt = 0;
        for (int i4 = 0; i4 < string2.length(); i4++) {
            iCharAt += string2.charAt(i4) - '0';
        }
        StringBuilder sb2 = new StringBuilder();
        int i5 = 0;
        int i6 = 0;
        while (i5 < string.length()) {
            char cCharAt2 = string.charAt(i5);
            int i7 = i6 + 1;
            if (i6 % 2 == 1) {
                sb2.append(cCharAt2);
            }
            i5++;
            i6 = i7;
        }
        String string3 = sb2.toString();
        ArrayList arrayList = new ArrayList(string3.length());
        for (int i8 = 0; i8 < string3.length(); i8++) {
            arrayList.add(Integer.valueOf(X((string3.charAt(i8) - '0') * 2)));
        }
        return (iCharAt + CollectionsKt.sumOfInt(arrayList)) % 10 == 0;
    }

    private static final int X(int i) {
        return (i / 10) + (i % 10);
    }

    public final String A() {
        return null;
    }

    public final boolean A0(String issuer) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        return clientSettingsHelper.c(issuer);
    }

    public final String B() {
        return null;
    }

    public final boolean B0(String date) {
        if (date != null && date.length() != 0) {
            try {
                int i = Integer.parseInt(StringsKt.take(StringsKt.replace$default(date, "/", "", false, 4, (Object) null), 2));
                if (1 <= i && i < 13) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    public final String C() {
        return null;
    }

    public final boolean C0(String addressLine) {
        int length;
        if (addressLine != null) {
            return new Regex("").matches(addressLine) && (length = StringsKt.trim(addressLine).toString().length()) >= 0 && length <= 30;
        }
        return true;
    }

    public final String D() {
        return null;
    }

    public final boolean D0(String phone, boolean isUsOrCan) throws IOException {
        if (!financialSettingsHelper.q()) {
            return true;
        }
        if (phone != null) {
            StringBuilder sb = new StringBuilder();
            int length = phone.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = phone.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            if (isUsOrCan) {
                return string.length() == 10;
            }
            int length2 = string.length();
            if (5 <= length2 && length2 < 16) {
                return true;
            }
        }
        return false;
    }

    public final String E() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b3  */
    public final boolean E0(String postalCode, String country) {
        f30.c cVar;
        f30.c cVar2;
        f30.c cVar3;
        f30.c cVar4;
        if (Intrinsics.areEqual(country, Locale.US.getCountry())) {
            return (postalCode != null && new Regex("^([a-zA-Z\\d\\s\\-])*$").matches(postalCode) && postalCode != null && postalCode.length() == 5) || !((cVar4 = selectedCountry) == null || cVar4.c());
        }
        if (Intrinsics.areEqual(country, Locale.CANADA.getCountry())) {
            return ((postalCode == null || !new Regex("").matches(postalCode) || StringsKt.isBlank(postalCode)) && ((cVar3 = selectedCountry) == null || cVar3.c())) ? false : true;
        }
        if (Intrinsics.areEqual(country, Locale.UK.getCountry())) {
            return (postalCode != null && new Regex("").matches(postalCode)) || !((cVar2 = selectedCountry) == null || cVar2.c());
        }
        if (postalCode == null || !new Regex("").matches(postalCode)) {
            cVar = selectedCountry;
            if (cVar != null || cVar.c()) {
                return false;
            }
        } else {
            IntRange intRange = new IntRange(1, 10);
            Integer numValueOf = postalCode != null ? Integer.valueOf(postalCode.length()) : null;
            if (numValueOf == null || !intRange.contains(numValueOf.intValue())) {
                cVar = selectedCountry;
                if (cVar != null) {
                }
                return false;
            }
        }
        return true;
    }

    public final boolean F() {
        Map<String, ? extends Object> map = globalData;
        Object obj = map != null ? map.get("CONFIRM_WALLET_DELETE") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean F0(String securityCode, g30.b issuer) {
        if (securityCode != null) {
            if (issuer == null) {
                return new Regex("^[0-9]{3,4}$").matches(securityCode);
            }
            if (a.$EnumSwitchMapping$0[issuer.ordinal()] == 1) {
                return securityCode.length() == 4;
            }
            if (securityCode.length() == 3) {
                return true;
            }
        }
        return false;
    }

    public final boolean G() {
        return shouldShowWalletMerge;
    }

    public final boolean G0(String state) {
        if (state != null) {
            return new Regex("").matches(state);
        }
        return true;
    }

    public final String H() {
        return null;
    }

    public final boolean H0(DisplayCard displayCard) {
        com.disney.wdpro.payments.models.c details;
        if ((displayCard != null ? displayCard.getIssuer() : null) == g30.b.GC) {
            return y0(displayCard.getDetails().x());
        }
        return F0((displayCard == null || (details = displayCard.getDetails()) == null) ? null : details.x(), displayCard != null ? displayCard.getIssuer() : null);
    }

    public final long I() {
        return ttp;
    }

    public final boolean I0(String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        return new Regex("^[0-9\\s]{16}$").matches(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null));
    }

    public final f30.e J() {
        return null;
    }

    public final String K() {
        return walletJwt;
    }

    public final boolean L() {
        return walletLookupError;
    }

    public final boolean M() {
        return walletMergeFlowCompleted;
    }

    public final boolean N() {
        return walletPartialError;
    }

    public final int O() {
        return yearLength;
    }

    public final boolean P(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return k.b(Double.valueOf(card.getAppliedAmount()));
    }

    public final boolean Q(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return card.getAppliedAmount() > card.getBalance();
    }

    public final boolean R() {
        return clean;
    }

    public final boolean S(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return card.getAppliedAmount() > orderTotal;
    }

    public final boolean T(DisplayCard card, boolean zeroAmountExcepted) {
        if (card == null) {
            return true;
        }
        a0 a0Var = financialSettingsHelper;
        boolean z = ((a0Var.w() || card.getDetails().f()) && card.getIssuer() == g30.b.GC) || (a0Var.x() && card.getIssuer() == g30.b.SV);
        return (S(card) || Q(card) || (P(card) && !zeroAmountExcepted) || ((!z || ((!card.getIsCardOnFile() && !card.getDetails().f()) || !H0(card))) && z && (card.getIsCardOnFile() || (card.getDetails().f() && card.getIssuer() != g30.b.SV)))) ? false : true;
    }

    public final boolean V(List<DisplayCard> cards) {
        if (cards == null) {
            return true;
        }
        List<DisplayCard> list = cards;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!INSTANCE.T((DisplayCard) it.next(), true)) {
                return false;
            }
        }
        return true;
    }

    public final void Y() {
        clean = false;
    }

    public final void Z() {
        oneClickReady = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b4, code lost:
    
        if (kotlinx.coroutines.i.g(r6, r8, r1) == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a0(p0 p0Var, String str, Function1<? super com.disney.wdpro.payments.models.g[], Unit> function1, com.disney.wdpro.payments.models.g[] gVarArr, Continuation<? super Unit> continuation) {
        b bVar;
        String str2;
        Function1<? super com.disney.wdpro.payments.models.g[], Unit> function2;
        com.disney.wdpro.payments.models.g[] gVarArr2;
        p0 p0Var2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2 f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            str2 = str;
            bVar.L$1 = str2;
            bVar.L$2 = function1;
            bVar.L$3 = gVarArr;
            bVar.label = 1;
            if (f2VarD.join(bVar) != coroutine_suspended) {
                function2 = function1;
                gVarArr2 = gVarArr;
                p0Var2 = p0Var;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            com.disney.wdpro.payments.models.g[] gVarArr3 = (com.disney.wdpro.payments.models.g[]) bVar.L$3;
            function2 = (Function1) bVar.L$2;
            String str3 = (String) bVar.L$1;
            p0Var2 = (p0) bVar.L$0;
            ResultKt.throwOnFailure(obj);
            gVarArr2 = gVarArr3;
            str2 = str3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        p2 p2VarC = g1.c();
        d dVar = new d(function2, str2, gVarArr2, null);
        bVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
        bVar.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        bVar.L$2 = SpillingKt.nullOutSpilledVariable(function2);
        bVar.L$3 = SpillingKt.nullOutSpilledVariable(gVarArr2);
        bVar.label = 2;
    }

    public final String b(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (StringsKt.contains$default(number, "/", false, 2, (Object) null)) {
            return number;
        }
        String strSubstring = number.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = number.substring(2, number.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + "/" + strSubstring2;
    }

    public final void b0(s sVar, String str) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "error");
        sVar.o("micro-blink-error", 2, str);
    }

    public final String c(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (!StringsKt.contains$default(number, "/", false, 2, (Object) null)) {
            int length = number.length();
            if (length == 3) {
                String strSubstring = number.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = number.substring(2, number.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return strSubstring + "/" + strSubstring2;
            }
            if (length == 4) {
                return f(number);
            }
        }
        return number;
    }

    public final void c0(s sVar, BlinkCardRecognizer.Result result) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        ArrayList arrayList = new ArrayList();
        String strL = result.l();
        Intrinsics.checkNotNullExpressionValue(strL, "getCardNumber(...)");
        if (strL.length() > 0) {
            arrayList.add("cardNumber");
        }
        String strB = result.n().b();
        Intrinsics.checkNotNullExpressionValue(strB, "getOriginalDateString(...)");
        if (strB.length() > 0) {
            arrayList.add("expiryDate");
        }
        String strM = result.m();
        Intrinsics.checkNotNullExpressionValue(strM, "getCvv(...)");
        if (strM.length() > 0) {
            arrayList.add("cvv");
        }
        String strP = result.p();
        Intrinsics.checkNotNullExpressionValue(strP, "getOwner(...)");
        if (strP.length() > 0) {
            arrayList.add("cardHolder");
        }
        sVar.y("micro-blink-success", 4, new r.DpayLogMessage(null, null, null, arrayList, 7, null));
    }

    public final String d(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (StringsKt.contains$default(number, " ", false, 2, (Object) null)) {
            return number;
        }
        String strSubstring = number.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = number.substring(4, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = number.substring(8, 12);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = number.substring(12);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return strSubstring + " " + strSubstring2 + " " + strSubstring3 + " " + strSubstring4;
    }

    public final void d0(boolean z) {
        authTimeout = z;
    }

    public final boolean e(Context context, s logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        try {
            zg0.g gVarB = zg0.f.b(context);
            Intrinsics.checkNotNullExpressionValue(gVarB, "getRecognizerCompatibilityStatus(...)");
            boolean z = true;
            if (gVarB == zg0.g.RECOGNIZER_SUPPORTED && zg0.f.a(CameraType.CAMERA_BACKFACE, context)) {
                a0 a0Var = financialSettingsHelper;
                if (a0Var.n().length() > 0) {
                    MicroblinkSDK.d(a0Var.n(), "com.disney.wdpro", context);
                    return true;
                }
            }
            String strName = gVarB.name();
            a0 a0Var2 = financialSettingsHelper;
            LogInstrumentation.e("MicroBlink", "Not Supported: " + strName + ", Key Available: " + (a0Var2.n().length() > 0));
            String strName2 = gVarB.name();
            if (a0Var2.n().length() <= 0) {
                z = false;
            }
            b0(logger, "MicroBlink Not Supported: " + strName2 + ", Key Available: " + z);
            return false;
        } catch (Exception e) {
            LogInstrumentation.e("MicroBlink", "Invalid License Key" + e.getMessage());
            b0(logger, "MicroBlink Invalid License Key" + e.getMessage());
            return false;
        }
    }

    public final void e0(String str) {
        authTimeoutMessage = str;
    }

    public final String f(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (number.length() < 4) {
            return number;
        }
        String strSubstring = number.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = number.substring(2, number.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + "/20" + strSubstring2;
    }

    public final void f0(String authToken2) {
        Intrinsics.checkNotNullParameter(authToken2, "authToken");
        authToken = authToken2;
    }

    public final String g(com.disney.wdpro.payments.models.a address) {
        Intrinsics.checkNotNullParameter(address, "address");
        String strD = address.d();
        Intrinsics.checkNotNullExpressionValue(strD, "getCountry(...)");
        return strD;
    }

    public final void g0(f30.c selectedCountry2) {
        Intrinsics.checkNotNullParameter(selectedCountry2, "selectedCountry");
        selectedCountry = selectedCountry2;
    }

    public final f30.a h() {
        return addressData;
    }

    public final void h0(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<set-?>");
        dIdHelper = rVar;
    }

    public final boolean i() {
        return authTimeout;
    }

    public final void i0(double d2) {
        orderTotal = d2;
    }

    public final String j() {
        return authTimeoutMessage;
    }

    public final void j0(boolean z) {
        shouldShowWalletMerge = z;
    }

    public final String k() {
        return authToken;
    }

    public final void k0(long j) {
        startTime = j;
    }

    public final v30.c.Companion l() {
        v30.c.Companion aVar = cardCountLimits;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardCountLimits");
        return null;
    }

    public final void l0(boolean z) {
        walletLookupError = z;
    }

    public final Map<String, String> m(String sizeOfIcon) {
        Intrinsics.checkNotNullParameter(sizeOfIcon, "sizeOfIcon");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("amx", "");
        linkedHashMap.put("cup", "");
        linkedHashMap.put("din", "");
        linkedHashMap.put("dnn", "");
        linkedHashMap.put("dvis", "");
        linkedHashMap.put("jcb", "");
        linkedHashMap.put("mas", "");
        linkedHashMap.put("vis", "");
        linkedHashMap.put("GIFT_CARD", "");
        linkedHashMap.put("REWARDS_CARD", "");
        return linkedHashMap;
    }

    public final void m0(boolean z) {
        walletMergeFlowCompleted = z;
    }

    public final String n() {
        return clientId;
    }

    public final void n0(int i) {
        yearLength = i;
    }

    public final g o() {
        return clientSettingsHelper;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    public final boolean o0(com.disney.wdpro.payments.models.a address) {
        boolean z;
        String strF;
        String strD;
        if (address != null) {
            e eVar = INSTANCE;
            if (eVar.p0(address.a()) && eVar.C0(address.b())) {
                String strC = address.c();
                Intrinsics.checkNotNullExpressionValue(strC, "getCity(...)");
                if (!eVar.u0(strC) || (strD = address.d()) == null || strD.length() == 0 || !eVar.E0(address.e(), address.d())) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (!Intrinsics.areEqual(address.d(), Locale.US.getCountry()) && !Intrinsics.areEqual(address.d(), Locale.CANADA.getCountry())) {
                return z && eVar.G0(address.f());
            }
            if (z && (strF = address.f()) != null && strF.length() != 0) {
                return true;
            }
        }
        return false;
    }

    public final f30.b p() {
        return contentCopyData;
    }

    public final boolean p0(String addressLine) {
        int length;
        return addressLine != null && new Regex("^[a-zA-Z\\d][a-zA-Z\\-\\d ./,:']+$").matches(addressLine) && 1 <= (length = StringsKt.trim(addressLine).toString().length()) && length <= 30;
    }

    public final List<com.disney.wdpro.payments.models.f> q() {
        return CollectionsKt.listOf(new com.disney.wdpro.payments.models.f[]{new com.disney.wdpro.payments.models.f("copy.CREDIT_CARD.formFieldLabels.storedCardCheckbox", null), new com.disney.wdpro.payments.models.f("copy.CREDIT_CARD.storeCardCheckboxExplanation", null), new com.disney.wdpro.payments.models.f("copy.CREDIT_CARD.storedCardTermsApp", null)});
    }

    public final boolean q0(String name) {
        return t0(name) && s0(name) && r0(name);
    }

    public final int r(g30.b issuerNameEnum) {
        return issuerNameEnum == g30.b.AMX ? 4 : 3;
    }

    public final boolean r0(String name) {
        return (name == null || name.length() == 0 || !new Regex("^(['A-Za-z.\\s\\-])*$").matches(name)) ? false : true;
    }

    public final r s() {
        r rVar = dIdHelper;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dIdHelper");
        return null;
    }

    public final boolean s0(String name) {
        return (name == null || name.length() == 0 || name.length() > 50) ? false : true;
    }

    public final String t() {
        return null;
    }

    public final boolean t0(String name) {
        String strReplace$default;
        return (name == null || name.length() == 0 || name == null || (strReplace$default = StringsKt.replace$default(name, " ", "", false, 4, (Object) null)) == null || !(StringsKt.isBlank(strReplace$default) ^ true) || name.length() < 2) ? false : true;
    }

    public final String u() {
        return null;
    }

    public final boolean u0(String city) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(city, "city");
        return new Regex("^(['A-Za-z\\s\\-.])*$").matches(city) && city.length() != 0 && (strReplace$default = StringsKt.replace$default(city, " ", "", false, 4, (Object) null)) != null && (StringsKt.isBlank(strReplace$default) ^ true) && city.length() >= 2 && city.length() <= 28;
    }

    public final String v() {
        return null;
    }

    public final boolean v0(String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        return new Regex("^[0-9]{14,16}$").matches(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null)) && W(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null));
    }

    public final String w(String field, String violatedRule) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(violatedRule, "violatedRule");
        return null;
    }

    public final boolean w0(String expiryDate) {
        Date date;
        if (expiryDate == null) {
            return false;
        }
        try {
            int length = expiryDate.length();
            if (length == 4) {
                date = new SimpleDateFormat("MMyy", Locale.getDefault()).parse(expiryDate);
            } else {
                if (length != 6) {
                    return false;
                }
                date = new SimpleDateFormat("MMyyyy", Locale.getDefault()).parse(expiryDate);
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance();
            return calendar.get(1) > calendar2.get(1) || (calendar.get(1) == calendar2.get(1) && calendar.get(2) >= calendar2.get(2));
        } catch (ParseException unused) {
            return false;
        }
    }

    public final a0 x() {
        return financialSettingsHelper;
    }

    public final boolean x0(String month, String year) {
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(year, "year");
        if (year.length() == 2 || year.length() == 4) {
            int i = Calendar.getInstance().get(1);
            int i2 = Calendar.getInstance().get(2) + 1;
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, i - 20);
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy", locale);
            simpleDateFormat.set2DigitYearStart(calendar.getTime());
            String str = new SimpleDateFormat("yyyy", locale).format(simpleDateFormat.parse(year));
            Intrinsics.checkNotNull(str);
            if (Integer.parseInt(str) > i) {
                return true;
            }
            if (Integer.parseInt(str) == i && Integer.parseInt(month) >= i2) {
                return true;
            }
        }
        return false;
    }

    public final String y(String iconName, String sizeOfIcon) {
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(sizeOfIcon, "sizeOfIcon");
        return null;
    }

    public final boolean y0(String securityCode) {
        IntRange intRange = new IntRange(4, 8);
        Integer numValueOf = securityCode != null ? Integer.valueOf(securityCode.length()) : null;
        return numValueOf != null && intRange.contains(numValueOf.intValue());
    }

    public final int z() {
        return 26;
    }

    public final boolean z0(g30.b issuer) {
        return clientSettingsHelper.c(String.valueOf(issuer));
    }
}
