package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OnlineCheckInCardListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR6\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010-\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/D3;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "object", "e", "(Ljava/lang/Object;)I", "view", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "Landroid/view/View;", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "value", "Ljava/util/List;", "getSmartKeys", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "smartKeys", "Ljava/util/Date;", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "t", "(Ljava/util/Date;)V", "selectedDate", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D3 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartKeyRealmObject> smartKeys;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Date selectedDate;

    public D3(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        this.smartKeys = C4423q.k();
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup container, int position, Object view) {
        C4448t.f(container, "container");
        C4448t.f(view, "view");
        container.removeView((View) view);
    }

    @Override // androidx.viewpager.widget.a
    public int d() {
        return this.smartKeys.size();
    }

    @Override // androidx.viewpager.widget.a
    public int e(Object object) {
        C4448t.f(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object h(ViewGroup container, int position) {
        C4448t.f(container, "container");
        E3 e10 = new E3(this.context, null, 0, 6, null);
        e10.setSmartKey(this.smartKeys.get(position));
        e10.setSelectedDate(this.selectedDate);
        container.addView(e10);
        return e10;
    }

    @Override // androidx.viewpager.widget.a
    public boolean i(View view, Object object) {
        C4448t.f(view, "view");
        C4448t.f(object, "object");
        return C4448t.a(view, object);
    }

    public final void t(Date date) {
        if (C4448t.a(this.selectedDate, date)) {
            return;
        }
        this.selectedDate = date;
    }

    public final void u(List<? extends SmartKeyRealmObject> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.smartKeys, value)) {
            return;
        }
        this.smartKeys = value;
    }
}
