package js;

import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.LinkToAccountModule;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface j {
    default ExperienceInfo.StylesConfig a() {
        return null;
    }

    default ExperienceInfo.Ctas b() {
        return null;
    }

    dp.g<LinkToAccountModule> c();

    dp.g<ExperienceInfo> d();

    default ExperienceInfo.Config getConfiguration() {
        return null;
    }
}
