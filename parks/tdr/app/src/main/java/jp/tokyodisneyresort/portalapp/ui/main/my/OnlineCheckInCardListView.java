package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: OnlineCheckInCardListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/OnlineCheckInCardListView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeys", "Ljava/util/Date;", "selectedDate", "Lza/G;", "a", "(Ljava/util/List;Ljava/util/Date;)V", "Landroidx/viewpager/widget/ViewPager;", "Lza/k;", "getPager", "()Landroidx/viewpager/widget/ViewPager;", "pager", "Ljp/tokyodisneyresort/portalapp/ui/main/my/D3;", "b", "Ljp/tokyodisneyresort/portalapp/ui/main/my/D3;", "onlineCheckInCardListAdapter", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInCardListView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k pager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final D3 onlineCheckInCardListAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInCardListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        this.pager = C1287j.e(this, R.id.pager);
        View.inflate(context, R.layout.custom_smart_check_in_list, this);
        D3 d3 = new D3(context);
        this.onlineCheckInCardListAdapter = d3;
        getPager().setAdapter(d3);
        setOrientation(1);
    }

    private final ViewPager getPager() {
        return (ViewPager) this.pager.getValue();
    }

    public final void a(List<? extends SmartKeyRealmObject> smartKeys, Date selectedDate) {
        C1346t.f(smartKeys, "smartKeys");
        this.onlineCheckInCardListAdapter.u(smartKeys);
        this.onlineCheckInCardListAdapter.t(selectedDate);
        this.onlineCheckInCardListAdapter.j();
        setVisibility(!smartKeys.isEmpty() ? 0 : 8);
    }
}
