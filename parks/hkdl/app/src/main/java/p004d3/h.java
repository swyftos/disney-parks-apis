package p004d3;

import e2.g;
import java.util.Comparator;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"Ld3/h;", "Ljava/util/Comparator;", "Ld3/v;", "Lkotlin/Comparator;", "<init>", "()V", "a", "b", "", "(Ld3/v;Ld3/v;)I", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class h implements Comparator<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f11788a = new h();

    private h() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(v a7, v b7) {
        g gVarL = a7.l();
        g gVarL2 = b7.l();
        int iCompare = Float.compare(gVarL.getLeft(), gVarL2.getLeft());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(gVarL.getTop(), gVarL2.getTop());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(gVarL.getBottom(), gVarL2.getBottom());
        return iCompare3 != 0 ? iCompare3 : Float.compare(gVarL.getRight(), gVarL2.getRight());
    }
}
