package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OnlineCheckInCardListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/OnlineCheckInCardListView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeys", "Ljava/util/Date;", "selectedDate", "Lza/G;", "a", "(Ljava/util/List;Ljava/util/Date;)V", "Landroidx/viewpager/widget/ViewPager;", "Lza/k;", "getPager", "()Landroidx/viewpager/widget/ViewPager;", "pager", "Ljp/tokyodisneyresort/portalapp/ui/main/my/D3;", "b", "Ljp/tokyodisneyresort/portalapp/ui/main/my/D3;", "onlineCheckInCardListAdapter", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInCardListView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p337za.k pager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final D3 onlineCheckInCardListAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInCardListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        this.pager = C4382l.e(this, R$id.pager);
        View.inflate(context, R$layout.custom_smart_check_in_list, this);
        D3 d10 = new D3(context);
        this.onlineCheckInCardListAdapter = d10;
        getPager().setAdapter(d10);
        setOrientation(1);
    }

    private final ViewPager getPager() {
        return (ViewPager) this.pager.getValue();
    }

    public final void a(List<? extends SmartKeyRealmObject> smartKeys, Date selectedDate) {
        C4448t.f(smartKeys, "smartKeys");
        this.onlineCheckInCardListAdapter.u(smartKeys);
        this.onlineCheckInCardListAdapter.t(selectedDate);
        this.onlineCheckInCardListAdapter.j();
        setVisibility(!smartKeys.isEmpty() ? 0 : 8);
    }
}
