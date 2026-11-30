package yi;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import gj.j;
import gj.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ]2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\f2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\f0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0016\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u00042\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010$\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00100\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\"\u00103\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b1\u0010)\"\u0004\b2\u0010+R\"\u00106\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010'\u001a\u0004\b4\u0010)\"\u0004\b5\u0010+R\"\u00109\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010'\u001a\u0004\b7\u0010)\"\u0004\b8\u0010+R$\u0010>\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010:\u001a\u0004\b;\u0010\u0014\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010L\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010/\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010S\u001a\u00020M8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010H\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010W\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010/\u001a\u0004\bU\u0010I\"\u0004\bV\u0010KR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00000X8\u0006¢\u0006\f\n\u0004\bB\u0010Y\u001a\u0004\b@\u0010ZR\"\u0010_\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010/\u001a\u0004\b]\u0010I\"\u0004\b^\u0010KR\"\u0010b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b`\u0010I\"\u0004\ba\u0010KR$\u0010j\u001a\u0004\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010m\u001a\u0004\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010e\u001a\u0004\b\\\u0010g\"\u0004\bl\u0010iR$\u0010p\u001a\u0004\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010e\u001a\u0004\bd\u0010g\"\u0004\bo\u0010iR$\u0010s\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010:\u001a\u0004\bT\u0010\u0014\"\u0004\br\u0010=R\"\u0010w\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010 \u001a\u0004\bu\u0010\b\"\u0004\bv\u0010#R\"\u0010z\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010'\u001a\u0004\bn\u0010)\"\u0004\by\u0010+R\"\u0010}\u001a\u00020M8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010H\u001a\u0004\b{\u0010P\"\u0004\b|\u0010RR\"\u0010\u007f\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010H\u001a\u0004\bN\u0010P\"\u0004\b~\u0010RR%\u0010\u0082\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b4\u0010/\u001a\u0005\b\u0080\u0001\u0010I\"\u0005\b\u0081\u0001\u0010KR%\u0010\u0085\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b!\u0010/\u001a\u0005\b\u0083\u0001\u0010I\"\u0005\b\u0084\u0001\u0010KR%\u0010\u0088\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0086\u0001\u0010/\u001a\u0004\b'\u0010I\"\u0005\b\u0087\u0001\u0010KR%\u0010\u008b\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bf\u0010/\u001a\u0005\b\u0089\u0001\u0010I\"\u0005\b\u008a\u0001\u0010KR)\u0010\u0090\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bO\u0010\u008c\u0001\u001a\u0005\b \u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b;\u0010:\u001a\u0004\bq\u0010\u0014\"\u0005\b\u0091\u0001\u0010=R&\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010:\u001a\u0004\bG\u0010\u0014\"\u0005\b\u0093\u0001\u0010=R&\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b(\u0010:\u001a\u0004\bk\u0010\u0014\"\u0005\b\u0095\u0001\u0010=R,\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0098\u0001\u001a\u0006\b\u0086\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R$\u0010\u009e\u0001\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bH\u0010H\u001a\u0004\bt\u0010P\"\u0005\b\u009d\u0001\u0010RR$\u0010 \u0001\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b`\u0010H\u001a\u0004\bx\u0010P\"\u0005\b\u009f\u0001\u0010R¨\u0006¡\u0001"}, d2 = {"Lyi/c;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "O", ResidentOffersDataFactory.EMPTY_STRING, "d", "()J", "Lkotlin/Function1;", ResidentOffersDataFactory.EMPTY_STRING, "predicate", "Ljava/util/LinkedList;", "f", "(Lkotlin/jvm/functions/Function1;)Ljava/util/LinkedList;", "Lkotlin/Pair;", "v0", "()Lkotlin/Pair;", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "viewLightList", "e", "(Ljava/util/LinkedList;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "buffer", "prefix", "childrenPrefix", "N", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V", "a", "J", "x", "l0", "(J)V", "recordingId", ResidentOffersDataFactory.EMPTY_STRING, "b", "I", "D", "()I", "u0", "(I)V", "width", "c", "n", "Z", "height", "v", "j0", "posX", "w", "k0", "posY", "g", "Q", "backgroundColor", "Ljava/lang/String;", "B", "q0", "(Ljava/lang/String;)V", "viewBitmapHash", ResidentOffersDataFactory.EMPTY_STRING, "h", "[B", "l", "()[B", "X", "([B)V", "encodedBitmap", "i", "F", "()Z", "R", "(Z)V", "isBitmapHashChanged", ResidentOffersDataFactory.EMPTY_STRING, "j", "A", "()F", "p0", "(F)V", "viewAlpha", "k", "L", "s0", "isVisible", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/List;", "()Ljava/util/List;", "children", "m", "H", "U", "isClipChildren", "G", "T", "isClickable", ResidentOffersDataFactory.EMPTY_STRING, "o", "Ljava/lang/CharSequence;", "z", "()Ljava/lang/CharSequence;", "n0", "(Ljava/lang/CharSequence;)V", "text", "p", "Y", "errorText", "q", "a0", "hintText", "r", "W", "editableText", "s", "u", "i0", "parentId", "t", "d0", "indexInParent", "C", "r0", "visibilityPercentage", "V", "clippedPercentage", "E", "P", "isAnimating", "M", "t0", "isWebView", "y", "b0", "isImage", "K", "o0", "isTransparent", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "e0", "(Ljava/lang/Boolean;)V", "isMasked", "f0", "maskingRule", "S", "className", "c0", "incrementalPath", "Lyi/d;", "Lyi/d;", "()Lyi/d;", "m0", "(Lyi/d;)V", "renderer", "g0", "originalPosX", "h0", "originalPosY", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewLight.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLight.kt\ncom/contentsquare/android/core/communication/sessionreplay/ViewLight\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1855#2,2:267\n1855#2,2:269\n*S KotlinDebug\n*F\n+ 1 ViewLight.kt\ncom/contentsquare/android/core/communication/sessionreplay/ViewLight\n*L\n148#1:267,2\n179#1:269,2\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static p<c> I = new p<>();

    @NotNull
    private static final j<c> J = new j() { // from class: yi.b
        @Override // gj.j
        public final Object create() {
            return c.w0();
        }
    };

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @Nullable
    private Boolean isMasked;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    private String maskingRule;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    private String className;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @Nullable
    private String incrementalPath;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @Nullable
    private d renderer;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private float originalPosX;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private float originalPosY;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private long recordingId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int width;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int height;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int posX;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int posY;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int backgroundColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private String viewBitmapHash;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private byte[] encodedBitmap;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isBitmapHashChanged;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float viewAlpha;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean isVisible;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final List<c> children = new ArrayList();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isClipChildren;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isClickable;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    private CharSequence text;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private CharSequence errorText;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private CharSequence hintText;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    private String editableText;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private long parentId;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int indexInParent;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private float visibilityPercentage;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private float clippedPercentage;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private boolean isAnimating;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean isWebView;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean isImage;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean isTransparent;

    /* JADX INFO: renamed from: yi.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR.\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010\"\u001a\u00020!8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lyi/c$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lyi/c;", "c", "()Lyi/c;", "viewLight", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lyi/c;)V", "previousViewLight", "currentViewLight", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lyi/c;Lyi/c;)Z", "Lgj/p;", "recycler", "Lgj/p;", "a", "()Lgj/p;", "setRecycler", "(Lgj/p;)V", "getRecycler$annotations", ResidentOffersDataFactory.EMPTY_STRING, "BUFFER_SIZE", "I", ResidentOffersDataFactory.EMPTY_STRING, "CLASS_NAME", "Ljava/lang/String;", "FULL_PATH", "NO_ID", "NO_INDEX_IN_PARENT", ResidentOffersDataFactory.EMPTY_STRING, "NO_PARENT_ID", "J", "PRIME_NUMBER", "Lgj/j;", "viewLightInstanceCreator", "Lgj/j;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final p<c> a() {
            return c.I;
        }

        public final boolean b(c previousViewLight, c currentViewLight) {
            Intrinsics.checkNotNullParameter(previousViewLight, "previousViewLight");
            Intrinsics.checkNotNullParameter(currentViewLight, "currentViewLight");
            return (!currentViewLight.getIsBitmapHashChanged() && previousViewLight.d() == currentViewLight.d() && previousViewLight.getBackgroundColor() == currentViewLight.getBackgroundColor()) ? false : true;
        }

        @NotNull
        public final c c() {
            c cVarA = a().a(c.J);
            cVarA.O();
            return cVarA;
        }

        public final void d(c viewLight) {
            Intrinsics.checkNotNullParameter(viewLight, "viewLight");
            List<c> listH = viewLight.h();
            int size = listH.size();
            for (int i = 0; i < size; i++) {
                d(listH.get(i));
            }
            a().b(viewLight);
        }

        private Companion() {
        }
    }

    private final void N(StringBuilder buffer, String prefix, String childrenPrefix) {
        buffer.append(prefix);
        buffer.append("id=");
        buffer.append(this.recordingId);
        buffer.append(" path=");
        buffer.append(this.incrementalPath);
        buffer.append(" pos=");
        buffer.append(this.posX);
        buffer.append(',');
        buffer.append(this.posY);
        buffer.append(';');
        buffer.append(this.width);
        buffer.append(',');
        buffer.append(this.height);
        buffer.append('\n');
        int size = this.children.size();
        int i = 0;
        while (i < size) {
            c cVar = this.children.get(i);
            String str = childrenPrefix + "├── ";
            StringBuilder sb = new StringBuilder();
            sb.append(childrenPrefix);
            sb.append(i != this.children.size() + (-1) ? "│   " : "    ");
            cVar.N(buffer, str, sb.toString());
            i++;
        }
    }

    private final void e(LinkedList<c> viewLightList, Function1<? super c, Boolean> predicate) {
        if (((Boolean) predicate.invoke(this)).booleanValue()) {
            viewLightList.add(0, this);
        }
        Iterator<T> it = this.children.iterator();
        while (it.hasNext()) {
            ((c) it.next()).e(viewLightList, predicate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c w0() {
        return new c();
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final float getViewAlpha() {
        return this.viewAlpha;
    }

    @Nullable
    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getViewBitmapHash() {
        return this.viewBitmapHash;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final float getVisibilityPercentage() {
        return this.visibilityPercentage;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getIsAnimating() {
        return this.isAnimating;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getIsBitmapHashChanged() {
        return this.isBitmapHashChanged;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final boolean getIsClickable() {
        return this.isClickable;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getIsClipChildren() {
        return this.isClipChildren;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final boolean getIsImage() {
        return this.isImage;
    }

    @Nullable
    /* JADX INFO: renamed from: J, reason: from getter */
    public final Boolean getIsMasked() {
        return this.isMasked;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final boolean getIsTransparent() {
        return this.isTransparent;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final boolean getIsWebView() {
        return this.isWebView;
    }

    public final void O() {
        this.recordingId = 0L;
        this.width = 0;
        this.height = 0;
        this.posX = 0;
        this.posY = 0;
        this.clippedPercentage = 0.0f;
        this.backgroundColor = 0;
        this.viewAlpha = 0.0f;
        this.isVisible = false;
        this.isClipChildren = true;
        this.viewBitmapHash = null;
        this.encodedBitmap = null;
        this.text = null;
        this.errorText = null;
        this.hintText = null;
        this.editableText = null;
        this.parentId = -1L;
        this.indexInParent = -1;
        this.children.clear();
        this.isAnimating = false;
        this.isBitmapHashChanged = false;
        this.visibilityPercentage = 1.0f;
        this.isWebView = false;
        this.isImage = false;
        this.isTransparent = false;
        this.isMasked = null;
        this.maskingRule = null;
        this.isClickable = false;
        this.className = null;
        this.incrementalPath = null;
        this.originalPosX = 0.0f;
        this.originalPosY = 0.0f;
        this.renderer = null;
    }

    public final void P(boolean z) {
        this.isAnimating = z;
    }

    public final void Q(int i) {
        this.backgroundColor = i;
    }

    public final void R(boolean z) {
        this.isBitmapHashChanged = z;
    }

    public final void S(String str) {
        this.className = str;
    }

    public final void T(boolean z) {
        this.isClickable = z;
    }

    public final void U(boolean z) {
        this.isClipChildren = z;
    }

    public final void V(float f) {
        this.clippedPercentage = f;
    }

    public final void W(String str) {
        this.editableText = str;
    }

    public final void X(byte[] bArr) {
        this.encodedBitmap = bArr;
    }

    public final void Y(CharSequence charSequence) {
        this.errorText = charSequence;
    }

    public final void Z(int i) {
        this.height = i;
    }

    public final void a0(CharSequence charSequence) {
        this.hintText = charSequence;
    }

    public final void b0(boolean z) {
        this.isImage = z;
    }

    public final void c0(String str) {
        this.incrementalPath = str;
    }

    public final long d() {
        long j = 31;
        long jFloatToIntBits = ((((((((((((((((long) this.width) * j) + ((long) this.height)) * j) + ((long) this.posX)) * j) + ((long) this.posY)) * j) + (this.isVisible ? 1L : 0L)) * j) + ((long) Float.floatToIntBits(this.viewAlpha))) * j) + (this.isClipChildren ? 1L : 0L)) * j) + (Intrinsics.areEqual(this.isMasked, Boolean.TRUE) ? 1L : 0L)) * j;
        CharSequence charSequence = this.text;
        long jHashCode = (jFloatToIntBits + ((long) (charSequence != null ? charSequence.hashCode() : 0))) * j;
        String str = this.editableText;
        long jHashCode2 = (jHashCode + ((long) (str != null ? str.hashCode() : 0))) * j;
        CharSequence charSequence2 = this.errorText;
        long jHashCode3 = (jHashCode2 + ((long) (charSequence2 != null ? charSequence2.hashCode() : 0))) * j;
        CharSequence charSequence3 = this.hintText;
        return jHashCode3 + ((long) (charSequence3 != null ? charSequence3.hashCode() : 0));
    }

    public final void d0(int i) {
        this.indexInParent = i;
    }

    public final void e0(Boolean bool) {
        this.isMasked = bool;
    }

    @NotNull
    public final LinkedList<c> f(Function1<? super c, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        LinkedList<c> linkedList = new LinkedList<>();
        e(linkedList, predicate);
        return linkedList;
    }

    public final void f0(String str) {
        this.maskingRule = str;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final void g0(float f) {
        this.originalPosX = f;
    }

    @NotNull
    public final List<c> h() {
        return this.children;
    }

    public final void h0(float f) {
        this.originalPosY = f;
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    public final void i0(long j) {
        this.parentId = j;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final float getClippedPercentage() {
        return this.clippedPercentage;
    }

    public final void j0(int i) {
        this.posX = i;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getEditableText() {
        return this.editableText;
    }

    public final void k0(int i) {
        this.posY = i;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final byte[] getEncodedBitmap() {
        return this.encodedBitmap;
    }

    public final void l0(long j) {
        this.recordingId = j;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final CharSequence getErrorText() {
        return this.errorText;
    }

    public final void m0(d dVar) {
        this.renderer = dVar;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final void n0(CharSequence charSequence) {
        this.text = charSequence;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final CharSequence getHintText() {
        return this.hintText;
    }

    public final void o0(boolean z) {
        this.isTransparent = z;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getIncrementalPath() {
        return this.incrementalPath;
    }

    public final void p0(float f) {
        this.viewAlpha = f;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getIndexInParent() {
        return this.indexInParent;
    }

    public final void q0(String str) {
        this.viewBitmapHash = str;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getMaskingRule() {
        return this.maskingRule;
    }

    public final void r0(float f) {
        this.visibilityPercentage = f;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final float getOriginalPosX() {
        return this.originalPosX;
    }

    public final void s0(boolean z) {
        this.isVisible = z;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final float getOriginalPosY() {
        return this.originalPosY;
    }

    public final void t0(boolean z) {
        this.isWebView = z;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(300);
        N(sb, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "treeStr.toString()");
        return string;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getParentId() {
        return this.parentId;
    }

    public final void u0(int i) {
        this.width = i;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final int getPosX() {
        return this.posX;
    }

    @NotNull
    public final Pair<LinkedList<c>, LinkedList<c>> v0() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList3.push(this);
        while (!linkedList3.isEmpty()) {
            Object objRemove = linkedList3.remove(0);
            Intrinsics.checkNotNullExpressionValue(objRemove, "stack.removeAt(0)");
            c cVar = (c) objRemove;
            if (!cVar.isWebView) {
                if (Intrinsics.areEqual(this.isMasked, Boolean.TRUE) && !cVar.isTransparent && cVar.children.isEmpty()) {
                    linkedList.add(0, cVar);
                } else {
                    linkedList2.add(0, cVar);
                }
                List<c> list = cVar.children;
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Iterable<com.contentsquare.android.core.communication.sessionreplay.ViewLight>");
                Iterator it = CollectionsKt.reversed(list).iterator();
                while (it.hasNext()) {
                    linkedList3.add(0, (c) it.next());
                }
            }
        }
        return new Pair<>(linkedList, linkedList2);
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getPosY() {
        return this.posY;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final long getRecordingId() {
        return this.recordingId;
    }

    @Nullable
    /* JADX INFO: renamed from: y, reason: from getter */
    public final d getRenderer() {
        return this.renderer;
    }

    @Nullable
    /* JADX INFO: renamed from: z, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }
}
