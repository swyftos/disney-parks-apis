package g3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 /2\u00020\u0001:\u0004G\u0013?AB)\b\u0000\u0012\u0016\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB=\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u0002\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002¢\u0006\u0004\b\b\u0010\u000eB)\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\b\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'J)\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)J)\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b+\u0010)J+\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010H\u0007¢\u0006\u0004\b-\u0010)J)\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b/\u0010)J\u001d\u00100\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020%2\b\u0010\u001d\u001a\u0004\u0018\u000102H\u0096\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u0000¢\u0006\u0004\b9\u0010:J1\u0010=\u001a\u00020\u00002\"\u0010<\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030;¢\u0006\u0004\b=\u0010>J7\u0010?\u001a\u00020\u00002(\u0010<\u001a$\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u00020;¢\u0006\u0004\b?\u0010>R*\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010C\u001a\u0004\bD\u00108R(\u0010F\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0003\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010@\u001a\u0004\bE\u0010BR(\u0010I\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0003\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010@\u001a\u0004\bH\u0010BR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u00028F¢\u0006\u0006\u001a\u0004\bJ\u0010BR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00028F¢\u0006\u0006\u001a\u0004\bK\u0010BR\u0014\u0010L\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u00106¨\u0006M"}, d2 = {"Lg3/e;", "", "", "Lg3/e$d;", "Lg3/e$a;", "annotations", "", "text", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "Lg3/j2;", "spanStyles", "Lg3/c0;", "paragraphStyles", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "(Ljava/lang/String;Ljava/util/List;)V", "", "index", "", "b", "(I)C", "startIndex", "endIndex", "t", "(II)Lg3/e;", "Lg3/x2;", "range", "u", "(J)Lg3/e;", "other", "s", "(Lg3/e;)Lg3/e;", "tag", "start", "end", "k", "(Ljava/lang/String;II)Ljava/util/List;", "", "q", "(Ljava/lang/String;II)Z", "j", "(II)Ljava/util/List;", "Lg3/b3;", "m", "Lg3/c3;", "n", "Lg3/k;", "e", "p", "(II)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "o", "(Lg3/e;)Z", "Lkotlin/Function1;", "transform", "r", "(Lkotlin/jvm/functions/Function1;)Lg3/e;", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "Ljava/lang/String;", "l", "i", "spanStylesOrNull", "d", "g", "paragraphStylesOrNull", "h", "f", "length", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1616:1\n35#2,5:1617\n251#2,2:1634\n35#2,5:1636\n253#2:1641\n103#2:1642\n35#2,5:1643\n104#2:1648\n251#2,2:1649\n35#2,5:1651\n253#2:1656\n231#2,2:1657\n35#2,5:1659\n233#2:1664\n231#2,2:1665\n35#2,5:1667\n233#2:1672\n231#2,2:1673\n35#2,5:1675\n233#2:1680\n103#2:1681\n35#2,5:1682\n104#2:1687\n1053#3:1622\n366#4:1623\n70#4:1624\n118#5,4:1625\n118#5,4:1630\n1#6:1629\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n*L\n121#1:1617,5\n221#1:1634,2\n221#1:1636,5\n221#1:1641\n231#1:1642\n231#1:1643,5\n231#1:1648\n246#1:1649,2\n246#1:1651,5\n246#1:1656\n263#1:1657,2\n263#1:1659,5\n263#1:1664\n281#1:1665,2\n281#1:1667,5\n281#1:1672\n297#1:1673,2\n297#1:1675,5\n297#1:1680\n306#1:1681\n306#1:1682,5\n306#1:1687\n137#1:1622\n148#1:1623\n151#1:1624\n153#1:1625,4\n177#1:1630,4\n*E\n"})
public final class e implements CharSequence {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u1.z<e, ?> f15722f = b2.L0();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<Range<? extends a>> annotations;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<Range<SpanStyle>> spanStylesOrNull;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<Range<ParagraphStyle>> paragraphStylesOrNull;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0007\u0002\u0003\u0004\u0005\u0006\u0007\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lg3/e$a;", "", "Lg3/i;", "Lg3/k;", "Lg3/c0;", "Lg3/j2;", "Lg3/m2;", "Lg3/b3;", "Lg3/c3;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
    }

    @Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u000215B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\tJ%\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"J-\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0007¢\u0006\u0004\b-\u0010.J%\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b1\u00102J%\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020 ¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u00032\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u000b¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0003¢\u0006\u0004\bD\u0010\u0006J\r\u0010E\u001a\u00020\u0007¢\u0006\u0004\bE\u0010FJ3\u0010K\u001a\u00020\u000b2\"\u0010J\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020I0H\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020I0H0GH\u0000¢\u0006\u0004\bK\u0010LJ9\u0010N\u001a\u00020\u000b2(\u0010J\u001a$\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020I0H\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020I0H0M0GH\u0000¢\u0006\u0004\bN\u0010LR\u0018\u0010\b\u001a\u00060Oj\u0002`P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010QR\"\u0010V\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020T0S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010UR\"\u0010W\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020I0S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010UR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010YR\u0011\u0010]\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Lg3/e$b;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "", "capacity", "<init>", "(I)V", "Lg3/e;", "text", "(Lg3/e;)V", "", "", "m", "(Ljava/lang/String;)V", "", "i", "(Ljava/lang/CharSequence;)Lg3/e$b;", "start", "end", "j", "(Ljava/lang/CharSequence;II)Lg3/e$b;", "", "char", "h", "(C)Lg3/e$b;", "k", "l", "(Lg3/e;II)V", "Lg3/j2;", "style", "e", "(Lg3/j2;II)V", "Lg3/c0;", "d", "(Lg3/c0;II)V", "tag", "annotation", "c", "(Ljava/lang/String;Ljava/lang/String;II)V", "Lg3/b3;", "ttsAnnotation", "f", "(Lg3/b3;II)V", "Lg3/c3;", "urlAnnotation", "g", "(Lg3/c3;II)V", "Lg3/k$b;", "url", "b", "(Lg3/k$b;II)V", "Lg3/k$a;", "clickable", "a", "(Lg3/k$a;II)V", "v", "(Lg3/j2;)I", "u", "(Lg3/c0;)I", "t", "(Ljava/lang/String;Ljava/lang/String;)I", "Lg3/k;", "link", "s", "(Lg3/k;)I", "q", "()V", "index", "r", "w", "()Lg3/e;", "Lkotlin/Function1;", "Lg3/e$d;", "Lg3/e$a;", "transform", "p", "(Lkotlin/jvm/functions/Function1;)V", "", "n", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "", "Lg3/e$b$b;", "", "Ljava/util/List;", "styleStack", "annotations", "Lg3/e$b$a;", "Lg3/e$b$a;", "bulletScope", "o", "()I", "length", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1616:1\n35#2,5:1617\n35#2,5:1622\n151#2,2:1639\n35#2,5:1641\n153#2:1646\n530#2,2:1647\n35#2,3:1649\n532#2:1652\n151#2,2:1653\n35#2,5:1655\n153#2:1660\n533#2,2:1661\n39#2:1663\n535#2:1664\n81#3,4:1627\n81#3,4:1631\n81#3,4:1635\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n*L\n541#1:1617,5\n559#1:1622,5\n999#1:1639,2\n999#1:1641,5\n999#1:1646\n1016#1:1647,2\n1016#1:1649,3\n1016#1:1652\n1017#1:1653,2\n1017#1:1655,5\n1017#1:1660\n1016#1:1661,2\n1016#1:1663\n1016#1:1664\n829#1:1627,4\n970#1:1631,4\n987#1:1635,4\n*E\n"})
    public static final class b implements Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final StringBuilder text;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<MutableRange<? extends Object>> styleStack;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<MutableRange<? extends a>> annotations;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final a bulletScope;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR,\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lg3/e$b$a;", "", "Lg3/e$b;", "builder", "<init>", "(Lg3/e$b;)V", "a", "Lg3/e$b;", "getBuilder$ui_text", "()Lg3/e$b;", "", "Lkotlin/Pair;", "Lu3/v;", "Lg3/i;", "b", "Ljava/util/List;", "getBulletListSettingStack$ui_text", "()Ljava/util/List;", "bulletListSettingStack", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final b builder;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final List<Pair<u3.v, i>> bulletListSettingStack = new ArrayList();

            public a(b bVar) {
                this.builder = bVar;
            }
        }

        public b() {
            this(0, 1, null);
        }

        public final void a(k.a clickable, int start, int end) {
            this.annotations.add(new MutableRange<>(clickable, start, end, null, 8, null));
        }

        public final void b(k.b url, int start, int end) {
            this.annotations.add(new MutableRange<>(url, start, end, null, 8, null));
        }

        public final void c(String tag, String annotation, int start, int end) {
            this.annotations.add(new MutableRange<>(m2.a(m2.b(annotation)), start, end, tag));
        }

        public final void d(ParagraphStyle style, int start, int end) {
            this.annotations.add(new MutableRange<>(style, start, end, null, 8, null));
        }

        public final void e(SpanStyle style, int start, int end) {
            this.annotations.add(new MutableRange<>(style, start, end, null, 8, null));
        }

        public final void f(b3 ttsAnnotation, int start, int end) {
            this.annotations.add(new MutableRange<>(ttsAnnotation, start, end, null, 8, null));
        }

        @Deprecated(message = "Use LinkAnnotation API for links instead", replaceWith = @ReplaceWith(expression = "addLink(, start, end)", imports = {}))
        public final void g(UrlAnnotation urlAnnotation, int start, int end) {
            this.annotations.add(new MutableRange<>(urlAnnotation, start, end, null, 8, null));
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b append(char c7) {
            this.text.append(c7);
            return this;
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b append(CharSequence text) {
            if (text instanceof e) {
                k((e) text);
                return this;
            }
            this.text.append(text);
            return this;
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b append(CharSequence text, int start, int end) {
            if (text instanceof e) {
                l((e) text, start, end);
                return this;
            }
            this.text.append(text, start, end);
            return this;
        }

        public final void k(e text) {
            int length = this.text.length();
            this.text.append(text.getText());
            List<Range<? extends a>> listC = text.c();
            if (listC != null) {
                int size = listC.size();
                for (int i6 = 0; i6 < size; i6++) {
                    Range<? extends a> range = listC.get(i6);
                    this.annotations.add(new MutableRange<>(range.g(), range.h() + length, range.f() + length, range.getTag()));
                }
            }
        }

        public final void l(e text, int start, int end) {
            int length = this.text.length();
            this.text.append((CharSequence) text.getText(), start, end);
            List listI = g.i(text, start, end, null, 4, null);
            if (listI != null) {
                int size = listI.size();
                for (int i6 = 0; i6 < size; i6++) {
                    Range range = (Range) listI.get(i6);
                    this.annotations.add(new MutableRange<>(range.g(), range.h() + length, range.f() + length, range.getTag()));
                }
            }
        }

        public final void m(String text) {
            this.text.append(text);
        }

        public final void n(Function1<? super Range<? extends a>, ? extends List<? extends Range<? extends a>>> transform) {
            List<MutableRange<? extends a>> list = this.annotations;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                List list2 = (List) transform.invoke(MutableRange.c(list.get(i6), 0, 1, null));
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    arrayList2.add(MutableRange.INSTANCE.a((Range) list2.get(i7)));
                }
                CollectionsKt.addAll(arrayList, arrayList2);
            }
            this.annotations.clear();
            this.annotations.addAll(arrayList);
        }

        public final int o() {
            return this.text.length();
        }

        public final void p(Function1<? super Range<? extends a>, ? extends Range<? extends a>> transform) {
            int size = this.annotations.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.annotations.set(i6, MutableRange.INSTANCE.a((Range) transform.invoke(MutableRange.c(this.annotations.get(i6), 0, 1, null))));
            }
        }

        public final void q() {
            if (this.styleStack.isEmpty()) {
                m3.a.c("Nothing to pop.");
            }
            List<MutableRange<? extends Object>> list = this.styleStack;
            list.remove(list.size() - 1).a(this.text.length());
        }

        public final void r(int index) {
            if (!(index < this.styleStack.size())) {
                m3.a.c(index + " should be less than " + this.styleStack.size());
            }
            while (this.styleStack.size() - 1 >= index) {
                q();
            }
        }

        public final int s(k link) {
            MutableRange<? extends a> mutableRange = new MutableRange<>(link, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int t(String tag, String annotation) {
            MutableRange<? extends a> mutableRange = new MutableRange<>(m2.a(m2.b(annotation)), this.text.length(), 0, tag, 4, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int u(ParagraphStyle style) {
            MutableRange<? extends a> mutableRange = new MutableRange<>(style, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final int v(SpanStyle style) {
            MutableRange<? extends a> mutableRange = new MutableRange<>(style, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        public final e w() {
            String string = this.text.toString();
            List<MutableRange<? extends a>> list = this.annotations;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(list.get(i6).b(this.text.length()));
            }
            return new e(string, arrayList);
        }

        public b(int i6) {
            this.text = new StringBuilder(i6);
            this.styleStack = new ArrayList();
            this.annotations = new ArrayList();
            this.bulletScope = new a(this);
        }

        /* JADX INFO: renamed from: g3.e$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\b\u0018\u0000 #*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0017B+\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u0017\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010¨\u0006$"}, d2 = {"Lg3/e$b$b;", "T", "", "item", "", "start", "end", "", "tag", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "defaultEnd", "Lg3/e$d;", "b", "(I)Lg3/e$d;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "getItem", "()Ljava/lang/Object;", "I", "getStart", "c", "getEnd", "(I)V", "d", "Ljava/lang/String;", "getTag", "e", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder$MutableRange\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1616:1\n81#2,4:1617\n81#2,4:1621\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder$MutableRange\n*L\n418#1:1617,4\n429#1:1621,4\n*E\n"})
        private static final /* data */ class MutableRange<T> {

            /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final T item;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            private final int start;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            private int end;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            private final String tag;

            /* JADX INFO: renamed from: g3.e$b$b$a, reason: from kotlin metadata */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lg3/e$b$b$a;", "", "<init>", "()V", "T", "Lg3/e$d;", "range", "Lg3/e$b$b;", "a", "(Lg3/e$d;)Lg3/e$b$b;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final <T> MutableRange<T> a(Range<T> range) {
                    return new MutableRange<>(range.g(), range.h(), range.f(), range.getTag());
                }

                private Companion() {
                }
            }

            public MutableRange(T t6, int i6, int i7, String str) {
                this.item = t6;
                this.start = i6;
                this.end = i7;
                this.tag = str;
            }

            public static /* synthetic */ Range c(MutableRange mutableRange, int i6, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    i6 = Integer.MIN_VALUE;
                }
                return mutableRange.b(i6);
            }

            public final void a(int i6) {
                this.end = i6;
            }

            public final Range<T> b(int defaultEnd) {
                int i6 = this.end;
                if (i6 != Integer.MIN_VALUE) {
                    defaultEnd = i6;
                }
                if (!(defaultEnd != Integer.MIN_VALUE)) {
                    m3.a.c("Item.end should be set first");
                }
                return new Range<>(this.item, this.start, defaultEnd, this.tag);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) other;
                return Intrinsics.areEqual(this.item, mutableRange.item) && this.start == mutableRange.start && this.end == mutableRange.end && Intrinsics.areEqual(this.tag, mutableRange.tag);
            }

            public int hashCode() {
                T t6 = this.item;
                return ((((((t6 == null ? 0 : t6.hashCode()) * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.end)) * 31) + this.tag.hashCode();
            }

            public String toString() {
                return "MutableRange(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
            }

            public /* synthetic */ MutableRange(Object obj, int i6, int i7, String str, int i8, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj, i6, (i8 & 4) != 0 ? Integer.MIN_VALUE : i7, (i8 & 8) != 0 ? "" : str);
            }
        }

        public /* synthetic */ b(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? 16 : i6);
        }

        public b(e eVar) {
            this(0, 1, null);
            k(eVar);
        }
    }

    /* JADX INFO: renamed from: g3.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n*L\n1#1,102:1\n137#2:103\n*E\n"})
    public static final class C0207e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t6, T t7) {
            return ComparisonsKt.compareValues(Integer.valueOf(((Range) t6).h()), Integer.valueOf(((Range) t7).h()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(List<? extends Range<? extends a>> list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.annotations = list;
        this.text = str;
        if (list != 0) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i6 = 0; i6 < size; i6++) {
                Range<SpanStyle> range = (Range) list.get(i6);
                if (range.g() instanceof SpanStyle) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    Intrinsics.checkNotNull(range, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                    arrayList.add(range);
                } else if (range.g() instanceof ParagraphStyle) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    Intrinsics.checkNotNull(range, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.ParagraphStyle>");
                    arrayList2.add(range);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.spanStylesOrNull = arrayList;
        this.paragraphStylesOrNull = arrayList2;
        List listSortedWith = arrayList2 != null ? CollectionsKt.sortedWith(arrayList2, new C0207e()) : null;
        List list2 = listSortedWith;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        androidx.collection.i0 i0VarD = androidx.collection.q.d(((Range) CollectionsKt.first(listSortedWith)).f());
        int size2 = listSortedWith.size();
        for (int i7 = 1; i7 < size2; i7++) {
            Range range2 = (Range) listSortedWith.get(i7);
            while (i0VarD._size != 0) {
                int i8 = i0VarD.i();
                if (range2.h() < i8) {
                    if (!(range2.f() <= i8)) {
                        m3.a.a("Paragraph overlap not allowed, end " + range2.f() + " should be less than or equal to " + i8);
                        break;
                    }
                    break;
                }
                i0VarD.p(i0VarD._size - 1);
            }
            i0VarD.k(range2.f());
        }
    }

    public final e a(Function1<? super Range<? extends a>, ? extends List<? extends Range<? extends a>>> transform) {
        b bVar = new b(this);
        bVar.n(transform);
        return bVar.w();
    }

    public char b(int index) {
        return this.text.charAt(index);
    }

    public final List<Range<? extends a>> c() {
        return this.annotations;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i6) {
        return b(i6);
    }

    public int d() {
        return this.text.length();
    }

    public final List<Range<k>> e(int start, int end) {
        List listEmptyList;
        List<Range<? extends a>> list = this.annotations;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Range<? extends a> range = list.get(i6);
                Range<? extends a> range2 = range;
                if ((range2.g() instanceof k) && g.j(start, end, range2.h(), range2.f())) {
                    listEmptyList.add(range);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return listEmptyList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof e)) {
            return false;
        }
        e eVar = (e) other;
        return Intrinsics.areEqual(this.text, eVar.text) && Intrinsics.areEqual(this.annotations, eVar.annotations);
    }

    public final List<Range<ParagraphStyle>> f() {
        List<Range<ParagraphStyle>> list = this.paragraphStylesOrNull;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final List<Range<ParagraphStyle>> g() {
        return this.paragraphStylesOrNull;
    }

    public final List<Range<SpanStyle>> h() {
        List<Range<SpanStyle>> list = this.spanStylesOrNull;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        List<Range<? extends a>> list = this.annotations;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final List<Range<SpanStyle>> i() {
        return this.spanStylesOrNull;
    }

    public final List<Range<String>> j(int start, int end) {
        List<Range<? extends a>> list = this.annotations;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Range<? extends a> range = list.get(i6);
            if ((range.g() instanceof m2) && g.j(start, end, range.h(), range.f())) {
                arrayList.add(n2.a(range));
            }
        }
        return arrayList;
    }

    public final List<Range<String>> k(String tag, int start, int end) {
        List<Range<? extends a>> list = this.annotations;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Range<? extends a> range = list.get(i6);
            if ((range.g() instanceof m2) && Intrinsics.areEqual(tag, range.getTag()) && g.j(start, end, range.h(), range.f())) {
                arrayList.add(n2.a(range));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return d();
    }

    public final List<Range<b3>> m(int start, int end) {
        List listEmptyList;
        List<Range<? extends a>> list = this.annotations;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Range<? extends a> range = list.get(i6);
                Range<? extends a> range2 = range;
                if ((range2.g() instanceof b3) && g.j(start, end, range2.h(), range2.f())) {
                    listEmptyList.add(range);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listEmptyList;
    }

    @Deprecated(message = "Use LinkAnnotation API instead", replaceWith = @ReplaceWith(expression = "getLinkAnnotations(start, end)", imports = {}))
    public final List<Range<UrlAnnotation>> n(int start, int end) {
        List listEmptyList;
        List<Range<? extends a>> list = this.annotations;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Range<? extends a> range = list.get(i6);
                Range<? extends a> range2 = range;
                if ((range2.g() instanceof UrlAnnotation) && g.j(start, end, range2.h(), range2.f())) {
                    listEmptyList.add(range);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listEmptyList;
    }

    public final boolean o(e other) {
        return Intrinsics.areEqual(this.annotations, other.annotations);
    }

    public final boolean p(int start, int end) {
        List<Range<? extends a>> list = this.annotations;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Range<? extends a> range = list.get(i6);
                if ((range.g() instanceof k) && g.j(start, end, range.h(), range.f())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean q(String tag, int start, int end) {
        List<Range<? extends a>> list = this.annotations;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Range<? extends a> range = list.get(i6);
                if ((range.g() instanceof m2) && Intrinsics.areEqual(tag, range.getTag()) && g.j(start, end, range.h(), range.f())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final e r(Function1<? super Range<? extends a>, ? extends Range<? extends a>> transform) {
        b bVar = new b(this);
        bVar.p(transform);
        return bVar.w();
    }

    public final e s(e other) {
        b bVar = new b(this);
        bVar.k(other);
        return bVar.w();
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public e subSequence(int startIndex, int endIndex) {
        if (!(startIndex <= endIndex)) {
            m3.a.a("start (" + startIndex + ") should be less or equal to end (" + endIndex + ')');
        }
        if (startIndex == 0 && endIndex == this.text.length()) {
            return this;
        }
        String strSubstring = this.text.substring(startIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new e((List<? extends Range<? extends a>>) g.g(this.annotations, startIndex, endIndex), strSubstring);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.text;
    }

    public final e u(long range) {
        return subSequence(x2.l(range), x2.k(range));
    }

    /* JADX INFO: renamed from: g3.e$d, reason: from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ>\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010\u0014¨\u0006!"}, d2 = {"Lg3/e$d;", "T", "", "item", "", "start", "end", "", "tag", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "(Ljava/lang/Object;II)V", "a", "()Ljava/lang/Object;", "b", "()I", "c", "d", "(Ljava/lang/Object;IILjava/lang/String;)Lg3/e$d;", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "g", "I", "h", "f", "Ljava/lang/String;", "i", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Range\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1616:1\n118#2,4:1617\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Range\n*L\n387#1:1617,4\n*E\n"})
    public static final /* data */ class Range<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final T item;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int start;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final int end;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String tag;

        public Range(T t6, int i6, int i7, String str) {
            this.item = t6;
            this.start = i6;
            this.end = i7;
            this.tag = str;
            if (i6 <= i7) {
                return;
            }
            m3.a.a("Reversed range is not supported");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Range e(Range range, Object obj, int i6, int i7, String str, int i8, Object obj2) {
            if ((i8 & 1) != 0) {
                obj = range.item;
            }
            if ((i8 & 2) != 0) {
                i6 = range.start;
            }
            if ((i8 & 4) != 0) {
                i7 = range.end;
            }
            if ((i8 & 8) != 0) {
                str = range.tag;
            }
            return range.d(obj, i6, i7, str);
        }

        public final T a() {
            return this.item;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        public final Range<T> d(T item, int start, int end, String tag) {
            return new Range<>(item, start, end, tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Range)) {
                return false;
            }
            Range range = (Range) other;
            return Intrinsics.areEqual(this.item, range.item) && this.start == range.start && this.end == range.end && Intrinsics.areEqual(this.tag, range.tag);
        }

        public final int f() {
            return this.end;
        }

        public final T g() {
            return this.item;
        }

        public final int h() {
            return this.start;
        }

        public int hashCode() {
            T t6 = this.item;
            return ((((((t6 == null ? 0 : t6.hashCode()) * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.end)) * 31) + this.tag.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public String toString() {
            return "Range(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
        }

        public Range(T t6, int i6, int i7) {
            this(t6, i6, i7, "");
        }
    }

    public /* synthetic */ e(String str, List list, List list2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i6 & 2) != 0 ? CollectionsKt.emptyList() : list, (i6 & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public e(String str, List<Range<SpanStyle>> list, List<Range<ParagraphStyle>> list2) {
        this((List<? extends Range<? extends a>>) g.e(list, list2), str);
    }

    public /* synthetic */ e(String str, List list, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (List<? extends Range<? extends a>>) ((i6 & 2) != 0 ? CollectionsKt.emptyList() : list));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(String str, List<? extends Range<? extends a>> list) {
        List<? extends Range<? extends a>> list2 = list;
        this(list2.isEmpty() ? null : list2, str);
    }
}
