package T6;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.aboutlibraries.R$id;
import com.mikepenz.aboutlibraries.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: LoaderItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"LT6/n;", "LX6/a;", "LT6/n$a;", "<init>", "()V", "Landroid/view/View;", "v", "n", "(Landroid/view/View;)LT6/n$a;", "", "getType", "()I", "type", "l", "layoutRes", "a", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class n extends X6.a<a> {

    /* JADX INFO: compiled from: LoaderItem.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LT6/n$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "headerView", "<init>", "(Landroid/view/View;)V", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a extends RecyclerView.F {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            t.f(view, "headerView");
        }
    }

    @Override // V6.l
    public int getType() {
        return R$id.loader_item_id;
    }

    @Override // X6.a
    public int l() {
        return R$layout.listloader_opensource;
    }

    @Override // X6.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a m(View v) {
        t.f(v, "v");
        return new a(v);
    }
}
