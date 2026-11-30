package kotlin;

import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import n9.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t4.e;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b&\u0018\u0000 \u0084\u00012\u00020\u0001:\u0004[YSWB'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u000e\u0010\b\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J;\u0010 \u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J9\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b$\u0010%J=\u0010'\u001a\u00020\u00132\n\u0010&\u001a\u00060\u0011j\u0002`\u00122\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b'\u0010(JG\u0010-\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)2\u0006\u0010,\u001a\u00020+2\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b-\u0010.J5\u00102\u001a\u00020\u000e2\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b2\u00103J7\u00104\u001a\u00020\u00132\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010/\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u00022\b\u00101\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000eH\u0002¢\u0006\u0004\b6\u00107J\u001b\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+08H\u0002¢\u0006\u0004\b9\u0010:J#\u0010<\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010;H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u000eH\u0002¢\u0006\u0004\b>\u00107J\u0013\u0010?\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00132\u0006\u0010B\u001a\u00020AH\u0000¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\bF\u0010GJ9\u0010H\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001b2\n\u0010&\u001a\u00060\u0011j\u0002`\u00122\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0007¢\u0006\u0004\bH\u0010IJ9\u0010J\u001a\u00060\u001aj\u0002`\u001b2\u000e\u0010&\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00122\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0000¢\u0006\u0004\bJ\u0010IJ\u001f\u0010L\u001a\u00020E2\u000e\u0010K\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0000¢\u0006\u0004\bL\u0010MJ\u001a\u0010O\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020EH\u0016¢\u0006\u0004\bQ\u0010RR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bW\u0010T\u001a\u0004\bX\u0010VR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010VR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010TR\u001d\u0010e\u001a\u0004\u0018\u00010`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010i\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010b\u001a\u0004\bg\u0010hR'\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010b\u001a\u0004\bk\u0010:R\u0016\u0010o\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR/\u0010q\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010b\u001a\u0004\bp\u0010=R!\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010b\u001a\u0004\br\u0010sR\u001d\u0010w\u001a\u0004\u0018\u00010\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010b\u001a\u0004\bv\u0010VR\u001d\u0010z\u001a\u0004\u0018\u00010`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010b\u001a\u0004\by\u0010dR\u0018\u0010|\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010TR\u001d\u0010\u007f\u001a\u0004\u0018\u00010`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010b\u001a\u0004\b~\u0010dR.\u0010\u0083\u0001\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u00138G@@X\u0086\u000e¢\u0006\u0015\n\u0004\bX\u0010n\u001a\u0005\b\u0080\u0001\u0010h\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020)8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010s¨\u0006\u0086\u0001"}, d2 = {"Lu8/e1;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "uriPattern", f.KEY_TRACK_ACTION, "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "uri", ResidentOffersDataFactory.EMPTY_STRING, "args", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "uriRegex", ResidentOffersDataFactory.EMPTY_STRING, "j", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/StringBuilder;)V", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", ResidentOffersDataFactory.EMPTY_STRING, "M", "(Landroid/net/Uri;)Z", "K", "(Ljava/lang/String;)Z", "L", "fragment", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/b0;", "arguments", "A", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Map;)V", "Lkotlin/text/MatchResult;", "result", "y", "(Lkotlin/text/MatchResult;Landroid/os/Bundle;Ljava/util/Map;)Z", "deepLink", "z", "(Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/Map;)Z", ResidentOffersDataFactory.EMPTY_STRING, "inputParams", "Lu8/e1$d;", "storedParam", "S", "(Ljava/util/List;Lu8/e1$d;Landroid/os/Bundle;Ljava/util/Map;)Z", "name", "value", "argument", "P", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Lu8/b0;)V", "Q", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Lu8/b0;)Z", "U", "()V", ResidentOffersDataFactory.EMPTY_STRING, "V", "()Ljava/util/Map;", "Lkotlin/Pair;", "R", "()Lkotlin/Pair;", "T", "Y", "(Ljava/lang/String;)Ljava/lang/String;", "Lu8/i1;", "deepLinkRequest", "N", "(Lu8/i1;)Z", ResidentOffersDataFactory.EMPTY_STRING, "C", "(Ljava/lang/String;)I", "v", "(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;", "x", "requestedLink", "k", "(Landroid/net/Uri;)I", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "G", "()Ljava/lang/String;", "b", "p", "c", "B", "d", "Ljava/util/List;", "pathArgs", "e", "pathRegex", "Lkotlin/text/Regex;", "f", "Lkotlin/Lazy;", "E", "()Lkotlin/text/Regex;", "pathPattern", "g", "I", "()Z", "isParameterizedQuery", "h", "F", "queryArgsMap", "i", "Z", "isSingleQueryParamValueOnly", "s", "fragArgsAndRegex", "r", "()Ljava/util/List;", "fragArgs", "l", "u", "fragRegex", "m", "t", "fragPattern", "n", "mimeTypeRegex", "o", "D", "mimeTypePattern", "H", "setExactDeepLink$navigation_common_release", "(Z)V", "isExactDeepLink", "q", "argumentsNames", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 8 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,835:1\n1368#2:836\n1454#2,5:837\n1567#2:886\n1598#2,3:887\n1601#2:891\n1567#2:892\n1598#2,4:893\n1863#2,2:921\n1863#2:923\n1567#2:925\n1598#2,3:926\n1601#2:930\n1864#2:931\n27#3:842\n46#3:843\n32#3,4:844\n31#3,7:854\n27#3:864\n46#3:865\n32#3,4:866\n31#3,7:876\n27#3:899\n46#3:900\n32#3,4:901\n31#3,7:911\n126#4:848\n153#4,3:849\n126#4:870\n153#4,3:871\n216#4,2:897\n126#4:905\n153#4,3:906\n37#5,2:852\n37#5,2:874\n37#5,2:909\n1#6:861\n1#6:883\n1#6:890\n1#6:918\n1#6:924\n106#7:862\n106#7:884\n106#7:919\n90#7:929\n106#7:932\n106#7:933\n90#7:934\n90#7:935\n46#8:863\n46#8:885\n46#8:920\n*S KotlinDebug\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink\n*L\n84#1:836\n84#1:837,5\n229#1:886\n229#1:887,3\n229#1:891\n246#1:892\n246#1:893,4\n307#1:921,2\n316#1:923\n325#1:925\n325#1:926,3\n325#1:930\n316#1:931\n186#1:842\n186#1:843\n186#1:844,4\n186#1:854,7\n210#1:864\n210#1:865\n210#1:866,4\n210#1:876,7\n305#1:899\n305#1:900\n305#1:901,4\n305#1:911,7\n186#1:848\n186#1:849,3\n210#1:870\n210#1:871,3\n268#1:897,2\n305#1:905\n305#1:906,3\n186#1:852,2\n210#1:874,2\n305#1:909,2\n186#1:861\n210#1:883\n305#1:918\n186#1:862\n210#1:884\n305#1:919\n336#1:929\n352#1:932\n381#1:933\n398#1:934\n196#1:935\n186#1:863\n210#1:885\n305#1:920\n*E\n"})
public final class e1 {

    @NotNull
    private static final b q = new b(null);

    @NotNull
    private static final Regex r = new Regex("^[a-zA-Z]+[+\\w\\-.]*:");

    @NotNull
    private static final Regex s = new Regex("\\{(.+?)\\}");

    @NotNull
    private static final Regex t = new Regex("http[s]?://");

    @NotNull
    private static final Regex u = new Regex(".*");

    @NotNull
    private static final Regex v = new Regex("([^/]*?|)");

    @NotNull
    private static final Regex w = new Regex("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String uriPattern;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final String action;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String mimeType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private String pathRegex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Lazy queryArgsMap;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isSingleQueryParamValueOnly;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Lazy fragArgsAndRegex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Lazy fragArgs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final Lazy fragRegex;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final Lazy fragPattern;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private String mimeTypeRegex;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final Lazy mimeTypePattern;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isExactDeepLink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<String> pathArgs = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Lazy pathPattern = LazyKt.lazy(new Function0() { // from class: u8.v0
        public final Object invoke() {
            return e1.W(this.a);
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Lazy isParameterizedQuery = LazyKt.lazy(new Function0() { // from class: u8.w0
        public final Object invoke() {
            return Boolean.valueOf(e1.J(this.a));
        }
    });

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00062\u00020\u0001:\u0001\rB\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lu8/e1$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "uriPattern", "d", "(Ljava/lang/String;)Lu8/e1$a;", f.KEY_TRACK_ACTION, "b", "mimeType", "c", "Lu8/e1;", "a", "()Lu8/e1;", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,835:1\n1#2:836\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private String uriPattern;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private String action;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private String mimeType;

        @NotNull
        public final e1 a() {
            return new e1(this.uriPattern, this.action, this.mimeType);
        }

        @NotNull
        public final a b(@NotNull String action) {
            Intrinsics.checkNotNullParameter(action, f.KEY_TRACK_ACTION);
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.action = action;
            return this;
        }

        @NotNull
        public final a c(@NotNull String mimeType) {
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.mimeType = mimeType;
            return this;
        }

        @NotNull
        public final a d(@NotNull String uriPattern) {
            Intrinsics.checkNotNullParameter(uriPattern, "uriPattern");
            this.uriPattern = uriPattern;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lu8/e1$b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlin/text/Regex;", "SCHEME_PATTERN", "Lkotlin/text/Regex;", "FILL_IN_PATTERN", "SCHEME_REGEX", "WILDCARD_REGEX", "PATH_REGEX", "QUERY_PATTERN", ResidentOffersDataFactory.EMPTY_STRING, "ANY_SYMBOLS_IN_THE_TAIL", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0005R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0005¨\u0006\u0013"}, d2 = {"Lu8/e1$c;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "mimeType", "<init>", "(Ljava/lang/String;)V", "other", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lu8/e1$c;)I", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "setType", "type", "b", "c", "setSubType", "subType", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink$MimeType\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,835:1\n739#2,9:836\n*S KotlinDebug\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink$MimeType\n*L\n448#1:836,9\n*E\n"})
    private static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private String type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private String subType;

        public c(@NotNull String str) {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(str, "mimeType");
            List listSplit = new Regex("/").split(str, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            }
            this.type = (String) listEmptyList.get(0);
            this.subType = (String) listEmptyList.get(1);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NotNull c other) {
            Intrinsics.checkNotNullParameter(other, "other");
            int i = Intrinsics.areEqual(this.type, other.type) ? 2 : 0;
            return Intrinsics.areEqual(this.subType, other.subType) ? i + 1 : i;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSubType() {
            return this.subType;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getType() {
            return this.type;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lu8/e1$d;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "name", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "d", "paramRegex", ResidentOffersDataFactory.EMPTY_STRING, "b", "Ljava/util/List;", "()Ljava/util/List;", "arguments", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private String paramRegex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<String> arguments = new ArrayList();

        public final void a(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.arguments.add(name);
        }

        @NotNull
        public final List<String> b() {
            return this.arguments;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getParamRegex() {
            return this.paramRegex;
        }

        public final void d(@Nullable String str) {
            this.paramRegex = str;
        }
    }

    public e1(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.uriPattern = str;
        this.action = str2;
        this.mimeType = str3;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.queryArgsMap = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: u8.x0
            public final Object invoke() {
                return e1.X(this.a);
            }
        });
        this.fragArgsAndRegex = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: u8.y0
            public final Object invoke() {
                return e1.l(this.a);
            }
        });
        this.fragArgs = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: u8.z0
            public final Object invoke() {
                return e1.m(this.a);
            }
        });
        this.fragRegex = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: u8.a1
            public final Object invoke() {
                return e1.o(this.a);
            }
        });
        this.fragPattern = LazyKt.lazy(new Function0() { // from class: u8.b1
            public final Object invoke() {
                return e1.n(this.a);
            }
        });
        this.mimeTypePattern = LazyKt.lazy(new Function0() { // from class: u8.c1
            public final Object invoke() {
                return e1.O(this.a);
            }
        });
        U();
        T();
    }

    private final void A(String fragment, Bundle savedState, Map<String, b0> arguments) {
        MatchResult matchResultMatchEntire;
        String value;
        Regex regexT = t();
        if (regexT == null || (matchResultMatchEntire = regexT.matchEntire(String.valueOf(fragment))) == null) {
            return;
        }
        List<String> listR = r();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listR, 10));
        int i = 0;
        for (Object obj : listR) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            MatchGroup matchGroup = matchResultMatchEntire.getGroups().get(i2);
            String strA = (matchGroup == null || (value = matchGroup.getValue()) == null) ? null : e2.a.a(value);
            if (strA == null) {
                strA = ResidentOffersDataFactory.EMPTY_STRING;
            }
            try {
                P(savedState, str, strA, arguments.get(str));
                arrayList.add(Unit.INSTANCE);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return;
            }
        }
    }

    private final Regex D() {
        return (Regex) this.mimeTypePattern.getValue();
    }

    private final Regex E() {
        return (Regex) this.pathPattern.getValue();
    }

    private final Map<String, d> F() {
        return (Map) this.queryArgsMap.getValue();
    }

    private final boolean I() {
        return ((Boolean) this.isParameterizedQuery.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(e1 e1Var) {
        String str = e1Var.uriPattern;
        return str != null && w.matches(str);
    }

    private final boolean K(String action) {
        String str = this.action;
        if (str == null) {
            return true;
        }
        if (action == null) {
            return false;
        }
        return Intrinsics.areEqual(str, action);
    }

    private final boolean L(String mimeType) {
        if (this.mimeType == null) {
            return true;
        }
        if (mimeType == null) {
            return false;
        }
        Regex regexD = D();
        Intrinsics.checkNotNull(regexD);
        return regexD.matches(mimeType);
    }

    private final boolean M(Uri uri) {
        if (E() == null) {
            return true;
        }
        if (uri == null) {
            return false;
        }
        Regex regexE = E();
        Intrinsics.checkNotNull(regexE);
        return regexE.matches(uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Regex O(e1 e1Var) {
        String str = e1Var.mimeTypeRegex;
        if (str != null) {
            return new Regex(str);
        }
        return null;
    }

    private final void P(Bundle savedState, String name, String value, b0 argument) {
        if (argument != null) {
            argument.a().d(savedState, name, value);
        } else {
            k.r(k.a(savedState), name, value);
        }
    }

    private final boolean Q(Bundle savedState, String name, String value, b0 argument) {
        if (!n9.c.b(n9.c.a(savedState), name)) {
            return true;
        }
        if (argument == null) {
            return false;
        }
        b2<Object> b2VarA = argument.a();
        b2VarA.e(savedState, name, value, b2VarA.a(savedState, name));
        return false;
    }

    private final Pair<List<String>, String> R() {
        String str = this.uriPattern;
        if (str == null) {
            return null;
        }
        e2 e2Var = e2.a;
        if (e2Var.d(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = e2Var.d(this.uriPattern).getFragment();
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(fragment);
        j(fragment, arrayList, sb);
        return TuplesKt.to(arrayList, sb.toString());
    }

    private final boolean S(List<String> inputParams, d storedParam, Bundle savedState, Map<String, b0> arguments) {
        Pair[] pairArr;
        Unit unitValueOf;
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        k.a(bundleA);
        Iterator<T> it = storedParam.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            b0 b0Var = arguments.get(str);
            b2<Object> b2VarA = b0Var != null ? b0Var.a() : null;
            if ((b2VarA instanceof j) && !b0Var.getIsDefaultValuePresent()) {
                j jVar = (j) b2VarA;
                jVar.h(bundleA, str, jVar.k());
            }
        }
        for (String str2 : inputParams) {
            String paramRegex = storedParam.getParamRegex();
            MatchResult matchResultMatchEntire = paramRegex != null ? new Regex(paramRegex).matchEntire(str2) : null;
            if (matchResultMatchEntire == null) {
                return false;
            }
            List<String> listB = storedParam.b();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
            int i = 0;
            for (Object obj : listB) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str3 = (String) obj;
                MatchGroup matchGroup = matchResultMatchEntire.getGroups().get(i2);
                String value = matchGroup != null ? matchGroup.getValue() : null;
                if (value == null) {
                    value = ResidentOffersDataFactory.EMPTY_STRING;
                }
                b0 b0Var2 = arguments.get(str3);
                try {
                    if (n9.c.b(n9.c.a(bundleA), str3)) {
                        unitValueOf = Boolean.valueOf(Q(bundleA, str3, value, b0Var2));
                    } else {
                        P(bundleA, str3, value, b0Var2);
                        unitValueOf = Unit.INSTANCE;
                    }
                } catch (IllegalArgumentException unused) {
                    unitValueOf = Unit.INSTANCE;
                }
                arrayList2.add(unitValueOf);
                i = i2;
            }
        }
        k.b(k.a(savedState), bundleA);
        return true;
    }

    private final void T() {
        if (this.mimeType == null) {
            return;
        }
        if (!new Regex("^[\\s\\S]+/[\\s\\S]+$").matches(this.mimeType)) {
            throw new IllegalArgumentException(("The given mimeType " + this.mimeType + " does not match to required \"type/subtype\" format").toString());
        }
        c cVar = new c(this.mimeType);
        this.mimeTypeRegex = StringsKt.replace$default("^(" + cVar.getType() + "|[*]+)/(" + cVar.getSubType() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, (Object) null);
    }

    private final void U() {
        if (this.uriPattern == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("^");
        if (!r.containsMatchIn(this.uriPattern)) {
            sb.append(t.getPattern());
        }
        boolean z = false;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("(\\?|#|$)"), this.uriPattern, 0, 2, (Object) null);
        if (matchResultFind$default != null) {
            String strSubstring = this.uriPattern.substring(0, matchResultFind$default.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            j(strSubstring, this.pathArgs, sb);
            if (!u.containsMatchIn(sb) && !v.containsMatchIn(sb)) {
                z = true;
            }
            this.isExactDeepLink = z;
            sb.append("($|(\\?(.)*)|(#(.)*))");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.pathRegex = Y(string);
    }

    private final Map<String, d> V() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (I()) {
            e2 e2Var = e2.a;
            String str = this.uriPattern;
            Intrinsics.checkNotNull(str);
            Uri uriD = e2Var.d(str);
            for (String str2 : uriD.getQueryParameterNames()) {
                StringBuilder sb = new StringBuilder();
                List<String> queryParameters = uriD.getQueryParameters(str2);
                if (queryParameters.size() > 1) {
                    throw new IllegalArgumentException(("Query parameter " + str2 + " must only be present once in " + this.uriPattern + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
                String str3 = (String) CollectionsKt.firstOrNull(queryParameters);
                if (str3 == null) {
                    this.isSingleQueryParamValueOnly = true;
                    str3 = str2;
                }
                int last = 0;
                d dVar = new d();
                for (MatchResult matchResultFind$default = Regex.find$default(s, str3, 0, 2, (Object) null); matchResultFind$default != null; matchResultFind$default = matchResultFind$default.next()) {
                    MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
                    Intrinsics.checkNotNull(matchGroup);
                    dVar.a(matchGroup.getValue());
                    if (matchResultFind$default.getRange().getFirst() > last) {
                        String strSubstring = str3.substring(last, matchResultFind$default.getRange().getFirst());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb.append(Regex.Companion.escape(strSubstring));
                    }
                    sb.append("([\\s\\S]+?)?");
                    last = matchResultFind$default.getRange().getLast() + 1;
                }
                if (last < str3.length()) {
                    Regex.Companion companion = Regex.Companion;
                    String strSubstring2 = str3.substring(last);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb.append(companion.escape(strSubstring2));
                }
                sb.append("$");
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                dVar.d(Y(string));
                linkedHashMap.put(str2, dVar);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Regex W(e1 e1Var) {
        String str = e1Var.pathRegex;
        if (str != null) {
            return new Regex(str, RegexOption.IGNORE_CASE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map X(e1 e1Var) {
        return e1Var.V();
    }

    private final String Y(String str) {
        if (StringsKt.contains$default(str, "\\Q", false, 2, (Object) null) && StringsKt.contains$default(str, "\\E", false, 2, (Object) null)) {
            return StringsKt.replace$default(str, ".*", "\\E.*\\Q", false, 4, (Object) null);
        }
        return StringsKt.contains$default(str, "\\.\\*", false, 2, (Object) null) ? StringsKt.replace$default(str, "\\.\\*", ".*", false, 4, (Object) null) : str;
    }

    private final void j(String uri, List<String> args, StringBuilder uriRegex) {
        int last = 0;
        for (MatchResult matchResultFind$default = Regex.find$default(s, uri, 0, 2, (Object) null); matchResultFind$default != null; matchResultFind$default = matchResultFind$default.next()) {
            MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
            Intrinsics.checkNotNull(matchGroup);
            args.add(matchGroup.getValue());
            if (matchResultFind$default.getRange().getFirst() > last) {
                Regex.Companion companion = Regex.Companion;
                String strSubstring = uri.substring(last, matchResultFind$default.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                uriRegex.append(companion.escape(strSubstring));
            }
            uriRegex.append(v.getPattern());
            last = matchResultFind$default.getRange().getLast() + 1;
        }
        if (last < uri.length()) {
            Regex.Companion companion2 = Regex.Companion;
            String strSubstring2 = uri.substring(last);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            uriRegex.append(companion2.escape(strSubstring2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair l(e1 e1Var) {
        return e1Var.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m(e1 e1Var) {
        List list;
        Pair<List<String>, String> pairS = e1Var.s();
        return (pairS == null || (list = (List) pairS.getFirst()) == null) ? new ArrayList() : list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Regex n(e1 e1Var) {
        String strU = e1Var.u();
        if (strU != null) {
            return new Regex(strU, RegexOption.IGNORE_CASE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(e1 e1Var) {
        Pair<List<String>, String> pairS = e1Var.s();
        if (pairS != null) {
            return (String) pairS.getSecond();
        }
        return null;
    }

    private final List<String> r() {
        return (List) this.fragArgs.getValue();
    }

    private final Pair<List<String>, String> s() {
        return (Pair) this.fragArgsAndRegex.getValue();
    }

    private final Regex t() {
        return (Regex) this.fragPattern.getValue();
    }

    private final String u() {
        return (String) this.fragRegex.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "argName");
        return !n9.c.b(n9.c.a(bundle), str);
    }

    private final boolean y(MatchResult result, Bundle savedState, Map<String, b0> arguments) {
        String value;
        List<String> list = this.pathArgs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            MatchGroup matchGroup = result.getGroups().get(i2);
            String strA = (matchGroup == null || (value = matchGroup.getValue()) == null) ? null : e2.a.a(value);
            if (strA == null) {
                strA = ResidentOffersDataFactory.EMPTY_STRING;
            }
            try {
                P(savedState, str, strA, arguments.get(str));
                arrayList.add(Unit.INSTANCE);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    private final boolean z(Uri deepLink, Bundle savedState, Map<String, b0> arguments) {
        String query;
        for (Map.Entry<String, d> entry : F().entrySet()) {
            String key = entry.getKey();
            d value = entry.getValue();
            List<String> queryParameters = deepLink.getQueryParameters(key);
            if (this.isSingleQueryParamValueOnly && (query = deepLink.getQuery()) != null && !Intrinsics.areEqual(query, deepLink.toString())) {
                queryParameters = CollectionsKt.listOf(query);
            }
            if (!S(queryParameters, value, savedState, arguments)) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final int C(@NotNull String mimeType) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        if (this.mimeType == null) {
            return -1;
        }
        Regex regexD = D();
        Intrinsics.checkNotNull(regexD);
        if (regexD.matches(mimeType)) {
            return new c(this.mimeType).compareTo(new c(mimeType));
        }
        return -1;
    }

    @Nullable
    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getUriPattern() {
        return this.uriPattern;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getIsExactDeepLink() {
        return this.isExactDeepLink;
    }

    public final boolean N(@NotNull i1 deepLinkRequest) {
        Intrinsics.checkNotNullParameter(deepLinkRequest, "deepLinkRequest");
        return M(deepLinkRequest.getUri()) && K(deepLinkRequest.getCom.disney.wdpro.analytics.f.KEY_TRACK_ACTION java.lang.String()) && L(deepLinkRequest.getMimeType());
    }

    public boolean equals(@Nullable Object other) {
        if (other != null && (other instanceof e1)) {
            e1 e1Var = (e1) other;
            if (Intrinsics.areEqual(this.uriPattern, e1Var.uriPattern) && Intrinsics.areEqual(this.action, e1Var.action) && Intrinsics.areEqual(this.mimeType, e1Var.mimeType)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.uriPattern;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mimeType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final int k(@Nullable Uri requestedLink) {
        if (requestedLink == null || this.uriPattern == null) {
            return 0;
        }
        return CollectionsKt.intersect(requestedLink.getPathSegments(), e2.a.d(this.uriPattern).getPathSegments()).size();
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @NotNull
    public final List<String> q() {
        List<String> list = this.pathArgs;
        Collection<d> collectionValues = F().values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((d) it.next()).b());
        }
        return CollectionsKt.plus(CollectionsKt.plus(list, arrayList), r());
    }

    @Nullable
    public final Bundle v(@NotNull Uri deepLink, @NotNull Map<String, b0> arguments) {
        MatchResult matchResultMatchEntire;
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Regex regexE = E();
        if (regexE == null || (matchResultMatchEntire = regexE.matchEntire(deepLink.toString())) == null) {
            return null;
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        final Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        k.a(bundleA);
        if (!y(matchResultMatchEntire, bundleA, arguments)) {
            return null;
        }
        if (I() && !z(deepLink, bundleA, arguments)) {
            return null;
        }
        A(deepLink.getFragment(), bundleA, arguments);
        if (d0.a(arguments, new Function1() { // from class: u8.d1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e1.w(bundleA, (String) obj));
            }
        }).isEmpty()) {
            return bundleA;
        }
        return null;
    }

    @NotNull
    public final Bundle x(@Nullable Uri deepLink, @NotNull Map<String, b0> arguments) {
        Pair[] pairArr;
        Regex regexE;
        MatchResult matchResultMatchEntire;
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        k.a(bundleA);
        if (deepLink != null && (regexE = E()) != null && (matchResultMatchEntire = regexE.matchEntire(deepLink.toString())) != null) {
            y(matchResultMatchEntire, bundleA, arguments);
            if (I()) {
                z(deepLink, bundleA, arguments);
            }
        }
        return bundleA;
    }
}
