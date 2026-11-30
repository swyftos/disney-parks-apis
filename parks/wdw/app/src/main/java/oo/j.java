package oo;

import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.LinkToAccountModule;

/* JADX INFO: loaded from: classes3.dex */
public interface j {
    default ExperienceInfo.StylesConfig a() {
        return null;
    }

    default ExperienceInfo.Ctas b() {
        return null;
    }

    com.disney.wdpro.dash.g<LinkToAccountModule> c();

    com.disney.wdpro.dash.g<ExperienceInfo> d();

    default ExperienceInfo.Config getConfiguration() {
        return null;
    }
}
