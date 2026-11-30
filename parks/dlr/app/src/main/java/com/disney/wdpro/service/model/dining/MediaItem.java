package com.disney.wdpro.service.model.dining;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class MediaItem implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> url = p.a();
    private p<String> type = p.a();
    private p<String> title = p.a();
    private p<String> alt = p.a();
    private p<String> transcodeTemplate = p.a();

    public String getAlt() {
        return (String) this.alt.h();
    }

    public String getTitle() {
        return (String) this.title.h();
    }

    public String getTranscodeTemplate() {
        return (String) this.transcodeTemplate.h();
    }

    public String getType() {
        return (String) this.type.h();
    }

    public String getUrl() {
        return (String) this.url.h();
    }
}
