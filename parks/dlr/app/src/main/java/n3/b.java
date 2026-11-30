package n3;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\n \r*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0015"}, d2 = {"Ln3/b;", "Ln3/l0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ln3/l;", "font", "Landroid/graphics/Typeface;", "d", "(Ln3/l;)Landroid/graphics/Typeface;", "c", "(Ln3/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", "a", "Landroid/content/Context;", "", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "cacheKey", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidFontLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class b implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Object cacheKey;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AndroidFontLoader", f = "AndroidFontLoader.android.kt", i = {1}, l = {55, 57}, m = "awaitLoad", n = {"font"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f19923o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f19924p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f19926r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f19924p = obj;
            this.f19926r |= androidx.customview.widget.a.INVALID_ID;
            return b.this.c(null, this);
        }
    }

    public b(@NotNull Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // n3.l0
    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public Object getCacheKey() {
        return this.cacheKey;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // n3.l0
    @Nullable
    public Object c(@NotNull l lVar, @NotNull Continuation<? super Typeface> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f19926r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f19926r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objD = aVar.f19924p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f19926r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objD);
            if (lVar instanceof n3.a) {
                ((n3.a) lVar).d();
                aVar.f19926r = 1;
                throw null;
            }
            if (!(lVar instanceof ResourceFont)) {
                throw new IllegalArgumentException("Unknown font type: " + lVar);
            }
            Context context = this.context;
            aVar.f19923o = lVar;
            aVar.f19926r = 2;
            objD = c.d((ResourceFont) lVar, context, aVar);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 == 1) {
                ResultKt.throwOnFailure(objD);
                return objD;
            }
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (l) aVar.f19923o;
            ResultKt.throwOnFailure(objD);
        }
        return r0.b((Typeface) objD, ((ResourceFont) lVar).getVariationSettings(), this.context);
    }

    @Override // n3.l0
    @Nullable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Typeface b(@NotNull l font) {
        Object obj;
        Typeface typefaceC;
        if (font instanceof n3.a) {
            ((n3.a) font).d();
            throw null;
        }
        if (!(font instanceof ResourceFont)) {
            return null;
        }
        ResourceFont resourceFont = (ResourceFont) font;
        int loadingStrategy = resourceFont.getLoadingStrategy();
        x.Companion companion = x.INSTANCE;
        if (x.e(loadingStrategy, companion.b())) {
            typefaceC = c.c(resourceFont, this.context);
        } else {
            if (!x.e(loadingStrategy, companion.c())) {
                if (x.e(loadingStrategy, companion.a())) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) x.g(resourceFont.getLoadingStrategy())));
            }
            try {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(c.c((ResourceFont) font, this.context));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            typefaceC = (Typeface) (Result.isFailure-impl(obj) ? null : obj);
        }
        return r0.b(typefaceC, resourceFont.getVariationSettings(), this.context);
    }
}
