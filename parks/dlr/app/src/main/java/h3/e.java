package h3;

import androidx.collection.j0;
import androidx.collection.s;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.n;
import z2.j;
import z2.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0011\u001a\u00020\u000b2\n\u0010\u0005\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\"J\u0015\u0010$\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\"J3\u0010%\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0004R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b%\u0010&R!\u0010+\u001a\f\u0012\b\u0012\u00060\u0004R\u00020\u00000'8\u0006¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*R(\u00101\u001a\b\u0018\u00010\u0004R\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00106\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u00102\u001a\u0004\b7\u00104\"\u0004\b8\u0010\"R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u0010\"R\"\u0010=\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00102\u001a\u0004\b;\u00104\"\u0004\b<\u0010\"R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lh3/e;", "", "<init>", "()V", "Lh3/e$a;", "entry", "Lx3/n;", "windowOffset", "screenOffset", "Landroidx/compose/ui/graphics/e1;", "viewToWindowMatrix", "", "currentMillis", "", "b", "(Lh3/e$a;JJ[FJ)V", "minDeadline", "a", "(Lh3/e$a;JJ[FJJ)J", "screen", "window", "matrix", "", "windowWidth", "windowHeight", "", "k", "(JJ[FII)Z", "id", "topLeft", "bottomRight", "e", "(IJJJ)V", "d", "(J)V", "c", "j", "f", "(Lh3/e$a;JJJ)V", "Landroidx/collection/j0;", "Landroidx/collection/j0;", "h", "()Landroidx/collection/j0;", "rectChangedMap", "Lh3/e$a;", "getGlobalChangeEntries", "()Lh3/e$a;", "setGlobalChangeEntries", "(Lh3/e$a;)V", "globalChangeEntries", "J", "g", "()J", "setMinDebounceDeadline", "minDebounceDeadline", "getWindowOffset-nOcc-ac", "setWindowOffset--gyyYBs", "getScreenOffset-nOcc-ac", "setScreenOffset--gyyYBs", "i", "setWindowSize", "windowSize", "[F", "getViewToWindowMatrix-3i98HWw", "()[F", "setViewToWindowMatrix-Q8lPUPs", "([F)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThrottledCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,529:1\n437#1,6:531\n427#1:561\n428#1,6:578\n434#1:591\n419#1,3:592\n422#1,3:600\n427#1:603\n428#1,6:620\n434#1:633\n419#1,6:634\n838#2:530\n838#2:599\n397#3,3:537\n354#3,6:540\n364#3,3:547\n367#3,9:551\n400#3:560\n397#3,3:562\n354#3,6:565\n364#3,3:572\n367#3,2:576\n370#3,6:584\n400#3:590\n397#3,3:604\n354#3,6:607\n364#3,3:614\n367#3,2:618\n370#3,6:626\n400#3:632\n397#3,3:640\n354#3,6:643\n364#3,3:650\n367#3,9:654\n400#3:663\n1399#4:546\n1270#4:550\n1399#4:571\n1270#4:575\n1399#4:613\n1270#4:617\n1399#4:649\n1270#4:653\n54#5:595\n59#5:597\n85#6:596\n90#6:598\n679#7:664\n1#8:665\n*S KotlinDebug\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n*L\n185#1:531,6\n207#1:561\n207#1:578,6\n207#1:591\n223#1:592,3\n223#1:600,3\n252#1:603\n252#1:620,6\n252#1:633\n263#1:634,6\n122#1:530\n231#1:599\n191#1:537,3\n191#1:540,6\n191#1:547,3\n191#1:551,9\n191#1:560\n207#1:562,3\n207#1:565,6\n207#1:572,3\n207#1:576,2\n207#1:584,6\n207#1:590\n252#1:604,3\n252#1:607,6\n252#1:614,3\n252#1:618,2\n252#1:626,6\n252#1:632\n427#1:640,3\n427#1:643,6\n427#1:650,3\n427#1:654,9\n427#1:663\n191#1:546\n191#1:550\n207#1:571\n207#1:575\n252#1:613\n252#1:617\n427#1:649\n427#1:653\n231#1:595\n231#1:597\n231#1:596\n231#1:598\n445#1:664\n445#1:665\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a globalChangeEntries;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long windowOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long screenOffset;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long windowSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private float[] viewToWindowMatrix;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0<a> rectChangedMap = s.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long minDebounceDeadline = -1;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u001d\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR#\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\n0\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R(\u0010,\u001a\b\u0018\u00010\u0000R\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0013\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010/R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b0\u0010/R\"\u00102\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0004\b1\u0010/R\"\u00104\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0013\u001a\u0004\b&\u0010\u0015\"\u0004\b3\u0010/¨\u00065"}, d2 = {"Lh3/e$a;", "", "", "topLeft", "bottomRight", "Lx3/n;", "windowOffset", "screenOffset", "Landroidx/compose/ui/graphics/e1;", "viewToWindowMatrix", "", "a", "(JJJJ[F)V", "", "I", "d", "()I", "id", "b", "J", "i", "()J", "throttleMillis", "c", "debounceMillis", "Lz2/j;", "Lz2/j;", "h", "()Lz2/j;", "node", "Lkotlin/Function1;", "Lh3/d;", "e", "Lkotlin/jvm/functions/Function1;", "getCallback", "()Lkotlin/jvm/functions/Function1;", "callback", "Lh3/e;", "f", "Lh3/e$a;", "g", "()Lh3/e$a;", "setNext", "(Lh3/e$a;)V", "next", "j", "n", "(J)V", "k", "l", "lastInvokeMillis", "m", "lastUninvokedFireMillis", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final long throttleMillis;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final long debounceMillis;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final j node;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final Function1<d, Unit> callback;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private a next;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private long topLeft;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private long bottomRight;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private long lastInvokeMillis;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private long lastUninvokedFireMillis;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e f12128k;

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(long topLeft, long bottomRight, long windowOffset, long screenOffset, @Nullable float[] viewToWindowMatrix) throws KotlinNothingValueException {
            d dVarA = f.a(this.node, topLeft, bottomRight, windowOffset, screenOffset, this.f12128k.getWindowSize(), viewToWindowMatrix);
            if (dVarA == null) {
                return;
            }
            this.callback.invoke(dVarA);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getBottomRight() {
            return this.bottomRight;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getDebounceMillis() {
            return this.debounceMillis;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getLastInvokeMillis() {
            return this.lastInvokeMillis;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getLastUninvokedFireMillis() {
            return this.lastUninvokedFireMillis;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final a getNext() {
            return this.next;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final j getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final long getThrottleMillis() {
            return this.throttleMillis;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final long getTopLeft() {
            return this.topLeft;
        }

        public final void k(long j6) {
            this.bottomRight = j6;
        }

        public final void l(long j6) {
            this.lastInvokeMillis = j6;
        }

        public final void m(long j6) {
            this.lastUninvokedFireMillis = j6;
        }

        public final void n(long j6) {
            this.topLeft = j6;
        }
    }

    public e() {
        n.Companion companion = n.INSTANCE;
        this.windowOffset = companion.b();
        this.screenOffset = companion.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final long a(a entry, long windowOffset, long screenOffset, float[] viewToWindowMatrix, long currentMillis, long minDeadline) throws KotlinNothingValueException {
        if (entry.getDebounceMillis() <= 0 || entry.getLastUninvokedFireMillis() <= 0) {
            return minDeadline;
        }
        if (currentMillis - entry.getLastUninvokedFireMillis() <= entry.getDebounceMillis()) {
            return Math.min(minDeadline, entry.getLastUninvokedFireMillis() + entry.getDebounceMillis());
        }
        entry.l(currentMillis);
        entry.m(-1L);
        entry.a(entry.getTopLeft(), entry.getBottomRight(), windowOffset, screenOffset, viewToWindowMatrix);
        return minDeadline;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void b(a entry, long windowOffset, long screenOffset, float[] viewToWindowMatrix, long currentMillis) throws KotlinNothingValueException {
        long lastInvokeMillis = entry.getLastInvokeMillis();
        boolean z5 = currentMillis - lastInvokeMillis > entry.getThrottleMillis() || lastInvokeMillis == Long.MIN_VALUE;
        boolean z6 = entry.getDebounceMillis() == 0;
        entry.m(currentMillis);
        if (z5 && z6) {
            entry.l(currentMillis);
            entry.a(entry.getTopLeft(), entry.getBottomRight(), windowOffset, screenOffset, viewToWindowMatrix);
        }
        if (z6) {
            return;
        }
        long j6 = this.minDebounceDeadline;
        long debounceMillis = entry.getDebounceMillis() + currentMillis;
        if (j6 <= 0 || debounceMillis >= j6) {
            return;
        }
        this.minDebounceDeadline = j6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void c(long currentMillis) throws KotlinNothingValueException {
        long j6 = this.windowOffset;
        long j7 = this.screenOffset;
        float[] fArr = this.viewToWindowMatrix;
        a aVar = this.globalChangeEntries;
        if (aVar != null) {
            for (a next = aVar; next != null; next = next.getNext()) {
                z2.j0 j0VarP = k.p(next.getNode());
                long offsetFromRoot = j0VarP.getOffsetFromRoot();
                long lastSize = j0VarP.getLastSize();
                next.n(offsetFromRoot);
                next.k((((long) (n.i(offsetFromRoot) + ((int) (lastSize >> 32)))) << 32) | (((long) (n.j(offsetFromRoot) + ((int) (lastSize & 4294967295L)))) & 4294967295L));
                b(next, j6, j7, fArr, currentMillis);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void d(long currentMillis) throws KotlinNothingValueException {
        e eVar = this;
        long j6 = eVar.windowOffset;
        long j7 = eVar.screenOffset;
        float[] fArr = eVar.viewToWindowMatrix;
        j0<a> j0Var = eVar.rectChangedMap;
        Object[] objArr = j0Var.values;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j8 = jArr[i6];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                long j9 = j8;
                int i8 = 0;
                while (i8 < i7) {
                    if ((j9 & 255) < 128) {
                        a next = (a) objArr[(i6 << 3) + i8];
                        while (next != null) {
                            int i9 = i8;
                            a aVar = next;
                            eVar.b(aVar, j6, j7, fArr, currentMillis);
                            next = aVar.getNext();
                            eVar = this;
                            i8 = i9;
                        }
                    }
                    j9 >>= 8;
                    i8++;
                    eVar = this;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            }
            i6++;
            eVar = this;
        }
    }

    public final void e(int id, long topLeft, long bottomRight, long currentMillis) {
        for (a aVarB = this.rectChangedMap.b(id); aVarB != null; aVarB = aVarB.getNext()) {
            f(aVarB, topLeft, bottomRight, currentMillis);
        }
    }

    public final void f(@NotNull a entry, long topLeft, long bottomRight, long currentMillis) {
        long lastInvokeMillis = entry.getLastInvokeMillis();
        long throttleMillis = entry.getThrottleMillis();
        long debounceMillis = entry.getDebounceMillis();
        boolean z5 = currentMillis - lastInvokeMillis >= throttleMillis || lastInvokeMillis == Long.MIN_VALUE;
        boolean z6 = debounceMillis == 0;
        boolean z7 = throttleMillis == 0;
        entry.n(topLeft);
        entry.k(bottomRight);
        boolean z8 = !(z6 || z7) || z6;
        if (z5 && z8) {
            entry.m(-1L);
            entry.l(currentMillis);
            entry.a(topLeft, bottomRight, this.windowOffset, this.screenOffset, this.viewToWindowMatrix);
        } else {
            if (z6) {
                return;
            }
            entry.m(currentMillis);
            long j6 = this.minDebounceDeadline;
            long j7 = currentMillis + debounceMillis;
            if (j6 <= 0 || j7 >= j6) {
                return;
            }
            this.minDebounceDeadline = j6;
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getMinDebounceDeadline() {
        return this.minDebounceDeadline;
    }

    @NotNull
    public final j0<a> h() {
        return this.rectChangedMap;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getWindowSize() {
        return this.windowSize;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:25:0x008c A[LOOP:0: B:8:0x0023->B:25:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0096 A[EDGE_INSN: B:39:0x0096->B:27:0x0096 BREAK  A[LOOP:0: B:8:0x0023->B:25:0x008c], SYNTHETIC] */
    public final void j(long currentMillis) throws KotlinNothingValueException {
        long j6;
        long jA;
        int i6;
        if (this.minDebounceDeadline > currentMillis) {
            return;
        }
        long j7 = this.windowOffset;
        long j8 = this.screenOffset;
        float[] fArr = this.viewToWindowMatrix;
        j0<a> j0Var = this.rectChangedMap;
        Object[] objArr = j0Var.values;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i7 = 0;
            jA = Long.MAX_VALUE;
            while (true) {
                long j9 = jArr[i7];
                j6 = Long.MAX_VALUE;
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i7 != length) {
                        break;
                        break;
                    }
                    i7++;
                } else {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    long j10 = j9;
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j10 & 255) < 128) {
                            a next = (a) objArr[(i7 << 3) + i9];
                            while (next != null) {
                                int i10 = i7;
                                a aVar = next;
                                jA = a(aVar, j7, j8, fArr, currentMillis, jA);
                                i9 = i9;
                                next = aVar.getNext();
                                i7 = i10;
                            }
                            i6 = i9;
                        } else {
                            i6 = i9;
                        }
                        j10 >>= 8;
                        i9 = i6 + 1;
                        i7 = i7;
                    }
                    int i11 = i7;
                    if (i8 != 8) {
                        break;
                    }
                    i7 = i11;
                    if (i7 != length) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
        } else {
            j6 = Long.MAX_VALUE;
            jA = Long.MAX_VALUE;
        }
        a next2 = this.globalChangeEntries;
        if (next2 != null) {
            long jA2 = jA;
            while (next2 != null) {
                jA2 = a(next2, j7, j8, fArr, currentMillis, jA2);
                next2 = next2.getNext();
            }
            jA = jA2;
        }
        if (jA == j6) {
            jA = -1;
        }
        this.minDebounceDeadline = jA;
    }

    public final boolean k(long screen, long window, @Nullable float[] matrix, int windowWidth, int windowHeight) {
        boolean z5;
        if (n.h(window, this.windowOffset)) {
            z5 = false;
        } else {
            this.windowOffset = window;
            z5 = true;
        }
        if (!n.h(screen, this.screenOffset)) {
            this.screenOffset = screen;
            z5 = true;
        }
        if (matrix != null) {
            this.viewToWindowMatrix = matrix;
            z5 = true;
        }
        long j6 = (((long) windowWidth) << 32) | (((long) windowHeight) & 4294967295L);
        if (j6 == this.windowSize) {
            return z5;
        }
        this.windowSize = j6;
        return true;
    }
}
