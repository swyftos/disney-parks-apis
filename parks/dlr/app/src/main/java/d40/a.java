package d40;

import com.disney.wdpro.dash.g;
import com.disney.wdpro.facility.model.FeatureMenuHeader;
import com.disney.wdpro.facility.model.FeatureMenuModule;
import com.disney.wdpro.facility.model.FeatureMenuSection;
import com.disney.wdpro.facility.model.FeatureMenuSignOut;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.i;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Ld40/a;", "", "", "Lcom/disney/wdpro/facility/model/FeatureMenuSection;", "sections", "Lzm0/i;", "Ld40/c;", "e", "(Ljava/util/List;)Lzm0/i;", "Lcom/disney/wdpro/facility/model/FeatureMenuHeader;", "header", "", "b", "(Lcom/disney/wdpro/facility/model/FeatureMenuHeader;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/FeatureMenuSignOut;", "signOut", "c", "(Lcom/disney/wdpro/facility/model/FeatureMenuSignOut;)Ljava/lang/String;", "", "d", "()V", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/FeatureMenuModule;", "a", "()Lcom/disney/wdpro/dash/g;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @NotNull
    g<FeatureMenuModule> a();

    @NotNull
    String b(@Nullable FeatureMenuHeader header);

    @NotNull
    String c(@Nullable FeatureMenuSignOut signOut);

    default void d() {
    }

    @NotNull
    i<List<c>> e(@Nullable List<? extends FeatureMenuSection> sections);
}
