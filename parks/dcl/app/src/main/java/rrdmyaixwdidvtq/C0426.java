package rrdmyaixwdidvtq;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.μμμμϑμϑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/datacollection/core/DisplayDataProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Lcom/inmobile/sse/datacollection/snapshots/models/DisplayInfo;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisplayDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisplayDataProvider.kt\ncom/inmobile/sse/datacollection/core/DisplayDataProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n31#2:43\n31#2:44\n1#3:45\n1549#4:46\n1620#4,3:47\n*S KotlinDebug\n*F\n+ 1 DisplayDataProvider.kt\ncom/inmobile/sse/datacollection/core/DisplayDataProvider\n*L\n22#1:43\n24#1:44\n30#1:46\n30#1:47,3\n*E\n"})
public final class C0426 extends AbstractC0306<List<? extends DisplayInfo>> {

    /* JADX INFO: renamed from: Ѻ047A047A047AѺѺ047A, reason: contains not printable characters */
    public static int f3371047A047A047A047A = 2;

    /* JADX INFO: renamed from: Ѻ047AѺ047AѺѺ047A, reason: contains not printable characters */
    public static int f3372047A047A047A = 47;

    /* JADX INFO: renamed from: ѺѺ047A047AѺѺ047A, reason: contains not printable characters */
    public static int f3373047A047A047A = 1;

    /* JADX INFO: renamed from: ййй0439йй0439, reason: contains not printable characters */
    private final Context f337404390439;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0426(Context appContext) {
        super(C0291.f26710453045304530453.m92450423(), null, 2, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f337404390439 = appContext;
    }

    /* JADX INFO: renamed from: Ѻ047AѺѺ047AѺ047A, reason: contains not printable characters */
    public static int m9919047A047A047A() {
        return 1;
    }

    /* JADX INFO: renamed from: ѺѺ047AѺ047AѺ047A, reason: contains not printable characters */
    public static int m9920047A047A047A() {
        return 2;
    }

    /* JADX INFO: renamed from: ѺѺѺѺ047AѺ047A, reason: contains not printable characters */
    public static int m9921047A047A() {
        return 69;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0306
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo92910464046404640464(Continuation<? super List<? extends DisplayInfo>> continuation) {
        List listListOf;
        try {
            Object systemService = ContextCompat.getSystemService(this.f337404390439, DisplayManager.class);
            Intrinsics.checkNotNull(systemService);
            Display[] displays = ((DisplayManager) systemService).getDisplays();
            Intrinsics.checkNotNullExpressionValue(displays, "appContext.getSystemServ…playManager>()!!.displays");
            listListOf = ArraysKt.toList(displays);
            int i = f3372047A047A047A;
            if ((i * (m9919047A047A047A() + i)) % m9920047A047A047A() != 0) {
                f3372047A047A047A = m9921047A047A();
                f3373047A047A047A = 31;
            }
        } catch (Exception unused) {
            Context context = this.f337404390439;
            int i2 = f3372047A047A047A;
            if ((i2 * (f3373047A047A047A + i2)) % f3371047A047A047A047A != 0) {
                f3372047A047A047A = m9921047A047A();
                f3373047A047A047A = m9921047A047A();
            }
            WindowManager windowManager = (WindowManager) ContextCompat.getSystemService(context, WindowManager.class);
            if (windowManager == null) {
                throw new IllegalStateException("WindowManager unavailable");
            }
            listListOf = CollectionsKt.listOf(windowManager.getDefaultDisplay());
        }
        List<Display> list = listListOf;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Display display : list) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getRealMetrics(displayMetrics);
            arrayList.add(new DisplayInfo(displayMetrics, display.getRotation()));
        }
        return arrayList;
    }
}
