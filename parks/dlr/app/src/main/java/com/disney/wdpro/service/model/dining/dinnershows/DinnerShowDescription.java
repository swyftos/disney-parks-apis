package com.disney.wdpro.service.model.dining.dinnershows;

import com.disney.wdpro.service.model.dining.MediaItem;
import com.google.common.base.p;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DinnerShowDescription implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> id = p.a();
    private p<String> text = p.a();
    private p<String> type = p.a();
    private p<DinnerShowSection> sections = p.a();
    private p<String> descriptionTemplate = p.a();
    private p<Map<String, MediaItem>> media = p.a();

    public String getId() {
        return (String) this.id.h();
    }

    public DinnerShowSection getSections() {
        return (DinnerShowSection) this.sections.h();
    }

    public String getText() {
        return (String) this.text.h();
    }

    public String getType() {
        return (String) this.type.h();
    }
}
