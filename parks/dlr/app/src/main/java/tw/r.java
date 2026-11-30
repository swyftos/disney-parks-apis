package tw;

import com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.HawkeyeManageSimpleMediaFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Ltw/r;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment;", "manageSimpleMediaFragment", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/HawkeyeManageSimpleMediaFragment;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface r {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Ltw/r$a;", "", "Ltw/h;", "manageSimpleMediaModule", "c", "(Ltw/h;)Ltw/r$a;", "Ltw/s;", "useCaseModule", "b", "(Ltw/s;)Ltw/r$a;", "Ltw/a;", "contentModule", "a", "(Ltw/a;)Ltw/r$a;", "Ltw/r;", "build", "()Ltw/r;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @NotNull
        a a(@NotNull tw.a contentModule);

        @NotNull
        a b(@NotNull s useCaseModule);

        @NotNull
        r build();

        @NotNull
        a c(@NotNull h manageSimpleMediaModule);
    }

    void a(@NotNull HawkeyeManageSimpleMediaFragment manageSimpleMediaFragment);
}
