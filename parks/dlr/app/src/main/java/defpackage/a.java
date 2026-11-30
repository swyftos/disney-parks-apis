package defpackage;

import com.disney.media.ar.plus.model.DisneyLens;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "Lcom/disney/media/ar/plus/model/DisneyLens;", "disneyLenses", "Lyk/a;", "b", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "a", "()Lyk/a;", "ar-plus-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyCarouselExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyCarouselExt.kt\nDisneyCarouselExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1869#2:36\n295#2,2:37\n1870#2:39\n*S KotlinDebug\n*F\n+ 1 DisneyCarouselExt.kt\nDisneyCarouselExtKt\n*L\n19#1:36\n21#1:37,2\n19#1:39\n*E\n"})
public final class a {
    @NotNull
    public static final yk.a a() {
        return new yk.a((LensesComponent.Lens) null, (DisneyLens) null, true, 3, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final List<yk.a> b(@NotNull List<? extends LensesComponent.Lens> list, @NotNull List<DisneyLens> list2) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(list2, "disneyLenses");
        ArrayList arrayList = new ArrayList();
        for (DisneyLens disneyLens : list2) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((LensesComponent.Lens) next).getId(), disneyLens.c()));
            LensesComponent.Lens lens = (LensesComponent.Lens) next;
            if (lens != null) {
                arrayList.add(new yk.a(lens, disneyLens, false, 4, (DefaultConstructorMarker) null));
            }
        }
        return arrayList;
    }
}
