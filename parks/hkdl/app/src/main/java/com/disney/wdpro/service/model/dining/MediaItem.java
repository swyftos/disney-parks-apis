package com.disney.wdpro.service.model.dining;

import com.google.common.base.m;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class MediaItem implements Serializable {
    private static final long serialVersionUID = 1;
    private m<String> url = m.a();
    private m<String> type = m.a();
    private m<String> title = m.a();
    private m<String> alt = m.a();
    private m<String> transcodeTemplate = m.a();

    public String getAlt() {
        return (String) this.alt.g();
    }

    public String getTitle() {
        return (String) this.title.g();
    }

    public String getTranscodeTemplate() {
        return (String) this.transcodeTemplate.g();
    }

    public String getType() {
        return (String) this.type.g();
    }

    public String getUrl() {
        return (String) this.url.g();
    }
}
