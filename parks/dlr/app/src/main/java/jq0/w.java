package jq0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/inmobile/sse/datacollection/core/DisplayDataProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Lcom/inmobile/sse/datacollection/snapshots/models/DisplayInfo;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisplayDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisplayDataProvider.kt\ncom/inmobile/sse/datacollection/core/DisplayDataProvider\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n31#2:43\n31#2:44\n1#3:45\n1549#4:46\n1620#4,3:47\n*S KotlinDebug\n*F\n+ 1 DisplayDataProvider.kt\ncom/inmobile/sse/datacollection/core/DisplayDataProvider\n*L\n22#1:43\n24#1:44\n30#1:46\n30#1:47,3\n*E\n"})
public final class w extends d<List<? extends DisplayInfo>> {
    public static int i = 47;
    public static int j = 1;
    public static int k = 2;

    @NotNull
    private final Context h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull Context context) {
        super(rrdmyaixwdidvtq.a.a.w(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context;
    }

    public static int i() {
        return 1;
    }

    public static int j() {
        return 2;
    }

    public static int k() {
        return 69;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super List<? extends DisplayInfo>> continuation) {
        List listListOf;
        try {
            Object systemService = androidx.core.content.a.getSystemService(this.h, DisplayManager.class);
            Intrinsics.checkNotNull(systemService);
            Display[] displays = ((DisplayManager) systemService).getDisplays();
            Intrinsics.checkNotNullExpressionValue(displays, "appContext.getSystemServ…playManager>()!!.displays");
            listListOf = ArraysKt.toList(displays);
            int i2 = i;
            if ((i2 * (i() + i2)) % j() != 0) {
                i = k();
                j = 31;
            }
        } catch (Exception unused) {
            Context context = this.h;
            int i3 = i;
            if ((i3 * (j + i3)) % k != 0) {
                i = k();
                j = k();
            }
            WindowManager windowManager = (WindowManager) androidx.core.content.a.getSystemService(context, WindowManager.class);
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
