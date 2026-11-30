package xw;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.m0;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.i;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.HawkeyeManageSimpleMediaFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ww.HawkeyeMediaTypeTab;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lxw/a;", "Landroidx/viewpager2/adapter/a;", "Landroidx/fragment/app/Fragment;", "homeFragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "", "Lww/e;", "mediaTabs", "", "J", "(Ljava/util/List;)V", "", "getItemCount", "()I", "position", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "Ljava/util/List;", "", "fragmentList", "I", "()Ljava/util/List;", "setFragmentList", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends androidx.viewpager2.adapter.a {
    public static final int $stable = 8;

    @NotNull
    private List<Fragment> fragmentList;

    @NotNull
    private List<HawkeyeMediaTypeTab> mediaTabs;

    /* JADX INFO: renamed from: xw.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0159a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[pu.b.values().length];
            try {
                iArr[pu.b.MAGIC_BAND_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pu.b.MAGIC_BANDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pu.b.MATCHED_ADMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[pu.b.MEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[pu.b.PIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "homeFragment");
        this.mediaTabs = new ArrayList();
        this.fragmentList = new ArrayList();
    }

    @NotNull
    public final List<Fragment> I() {
        return this.fragmentList;
    }

    public final void J(@NotNull List<HawkeyeMediaTypeTab> mediaTabs) {
        Intrinsics.checkNotNullParameter(mediaTabs, "mediaTabs");
        this.mediaTabs = mediaTabs;
        notifyDataSetChanged();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public Fragment createFragment(int position) throws NoWhenBranchMatchedException {
        Fragment m0Var;
        HawkeyeMediaTypeTab hawkeyeMediaTypeTab = this.mediaTabs.get(position);
        String accessibilityText = hawkeyeMediaTypeTab.getTabTitle().getAccessibilityText();
        int i = C0159a.$EnumSwitchMapping$0[hawkeyeMediaTypeTab.getId().ordinal()];
        if (i == 1) {
            m0Var = new m0();
        } else if (i == 2) {
            m0Var = HawkeyeManageSimpleMediaFragment.INSTANCE.a(new HawkeyeManageSimpleMediaFragment.ManageSimpleMediaFragmentParams(vw.b.MAGIC_BAND, accessibilityText));
        } else if (i == 3) {
            m0Var = HawkeyeManageSimpleMediaFragment.INSTANCE.a(new HawkeyeManageSimpleMediaFragment.ManageSimpleMediaFragmentParams(vw.b.ADMISSION, accessibilityText));
        } else if (i == 4) {
            m0Var = HawkeyeManageSimpleMediaFragment.INSTANCE.a(new HawkeyeManageSimpleMediaFragment.ManageSimpleMediaFragmentParams(vw.b.MAIN_ENTRANCE_PASS, accessibilityText));
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            m0Var = new i();
        }
        this.fragmentList.add(position, m0Var);
        return m0Var;
    }

    public int getItemCount() {
        return this.mediaTabs.size();
    }
}
