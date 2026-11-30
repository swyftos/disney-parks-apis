package com.disney.wdpro.park;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/g0;", "", "Lcom/disney/wdpro/park/o0;", "parkApplication", "", "l", "(Lcom/disney/wdpro/park/o0;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface g0 extends s0, com.disney.wdpro.facilityui.b, ProfileUIComponentProvider, com.disney.wdpro.commons.di.b, h80.p {
    @NotNull
    RemoteConfiguration getRemoteConfiguration();

    void l(@NotNull o0 parkApplication);
}
