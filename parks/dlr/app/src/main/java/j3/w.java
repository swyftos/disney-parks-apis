package j3;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0014\u0010\u001fR\u001b\u0010\"\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR \u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001bR\u0014\u0010)\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010(¨\u0006*"}, d2 = {"Lj3/w;", "Lj3/e0;", "Lj3/e;", "annotatedString", "Lj3/g3;", "style", "", "Lj3/e$d;", "Lj3/j0;", "placeholders", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "<init>", "(Lj3/e;Lj3/g3;Ljava/util/List;Lx3/d;Ln3/m$b;)V", "Lj3/h0;", "defaultStyle", "l", "(Lj3/h0;Lj3/h0;)Lj3/h0;", "a", "Lj3/e;", "g", "()Lj3/e;", "b", "Ljava/util/List;", "i", "()Ljava/util/List;", "", "c", "Lkotlin/Lazy;", "()F", "minIntrinsicWidth", "d", "maxIntrinsicWidth", "Lj3/d0;", "e", "h", "infoList", "", "()Z", "hasStaleResolvedFonts", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiParagraphIntrinsics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,157:1\n1280#2:158\n1282#2:164\n1281#2,3:165\n151#3,2:159\n35#3,3:161\n39#3:168\n153#3:169\n103#3:170\n35#3,5:171\n104#3:176\n169#3,12:177\n169#3,12:189\n*S KotlinDebug\n*F\n+ 1 MultiParagraphIntrinsics.kt\nandroidx/compose/ui/text/MultiParagraphIntrinsics\n*L\n98#1:158\n98#1:164\n98#1:165,3\n98#1:159,2\n98#1:161,3\n98#1:168\n98#1:169\n125#1:170\n125#1:171,5\n125#1:176\n79#1:177,12\n85#1:189,12\n*E\n"})
public final class w implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e annotatedString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy minIntrinsicWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy maxIntrinsicWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<ParagraphIntrinsicInfo> infoList;

    public w(@NotNull e eVar, @NotNull TextStyle textStyle, @NotNull List<e.Range<Placeholder>> list, @NotNull x3.d dVar, @NotNull n3.m.b bVar) {
        this.annotatedString = eVar;
        this.placeholders = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.minIntrinsicWidth = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: j3.u
            public final Object invoke() {
                return Float.valueOf(w.k(this.f17082a));
            }
        });
        this.maxIntrinsicWidth = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: j3.v
            public final Object invoke() {
                return Float.valueOf(w.j(this.f17084a));
            }
        });
        ParagraphStyle paragraphStyle = textStyle.getParagraphStyle();
        List<e.Range<ParagraphStyle>> listK = g.k(eVar, paragraphStyle);
        ArrayList arrayList = new ArrayList(listK.size());
        int size = listK.size();
        for (int i6 = 0; i6 < size; i6++) {
            e.Range<ParagraphStyle> range = listK.get(i6);
            e eVarL = g.l(eVar, range.h(), range.f());
            ParagraphStyle paragraphStyleL = l(range.g(), paragraphStyle);
            String text = eVarL.getText();
            TextStyle textStyleI = textStyle.I(paragraphStyleL);
            List<e.Range<? extends e.a>> listC = eVarL.c();
            if (listC == null) {
                listC = CollectionsKt.emptyList();
            }
            arrayList.add(new ParagraphIntrinsicInfo(f0.a(text, textStyleI, listC, dVar, bVar, x.b(i(), range.h(), range.f())), range.h(), range.f()));
        }
        this.infoList = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(w wVar) {
        ParagraphIntrinsicInfo paragraphIntrinsicInfo;
        e0 intrinsics;
        List<ParagraphIntrinsicInfo> list = wVar.infoList;
        if (list.isEmpty()) {
            paragraphIntrinsicInfo = null;
        } else {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = list.get(0);
            float fB = paragraphIntrinsicInfo2.getIntrinsics().b();
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i6 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = list.get(i6);
                    float fB2 = paragraphIntrinsicInfo3.getIntrinsics().b();
                    if (Float.compare(fB, fB2) < 0) {
                        paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                        fB = fB2;
                    }
                    if (i6 == lastIndex) {
                        break;
                    }
                    i6++;
                }
            }
            paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
        }
        ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
        if (paragraphIntrinsicInfo4 == null || (intrinsics = paragraphIntrinsicInfo4.getIntrinsics()) == null) {
            return 0.0f;
        }
        return intrinsics.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(w wVar) {
        ParagraphIntrinsicInfo paragraphIntrinsicInfo;
        e0 intrinsics;
        List<ParagraphIntrinsicInfo> list = wVar.infoList;
        if (list.isEmpty()) {
            paragraphIntrinsicInfo = null;
        } else {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = list.get(0);
            float fA = paragraphIntrinsicInfo2.getIntrinsics().a();
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i6 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = list.get(i6);
                    float fA2 = paragraphIntrinsicInfo3.getIntrinsics().a();
                    if (Float.compare(fA, fA2) < 0) {
                        paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                        fA = fA2;
                    }
                    if (i6 == lastIndex) {
                        break;
                    }
                    i6++;
                }
            }
            paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
        }
        ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
        if (paragraphIntrinsicInfo4 == null || (intrinsics = paragraphIntrinsicInfo4.getIntrinsics()) == null) {
            return 0.0f;
        }
        return intrinsics.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ParagraphStyle l(ParagraphStyle style, ParagraphStyle defaultStyle) {
        return !u3.l.j(style.getTextDirection(), u3.l.INSTANCE.f()) ? style : ParagraphStyle.b(style, 0, defaultStyle.getTextDirection(), 0L, null, null, null, 0, 0, null, 509, null);
    }

    @Override // j3.e0
    public float a() {
        return ((Number) this.minIntrinsicWidth.getValue()).floatValue();
    }

    @Override // j3.e0
    public float b() {
        return ((Number) this.maxIntrinsicWidth.getValue()).floatValue();
    }

    @Override // j3.e0
    public boolean c() {
        List<ParagraphIntrinsicInfo> list = this.infoList;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (list.get(i6).getIntrinsics().c()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final e getAnnotatedString() {
        return this.annotatedString;
    }

    @NotNull
    public final List<ParagraphIntrinsicInfo> h() {
        return this.infoList;
    }

    @NotNull
    public final List<e.Range<Placeholder>> i() {
        return this.placeholders;
    }
}
