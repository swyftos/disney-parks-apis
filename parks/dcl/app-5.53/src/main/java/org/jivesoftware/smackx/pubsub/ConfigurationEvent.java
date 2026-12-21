package org.jivesoftware.smackx.pubsub;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smackx.pubsub.form.FilledConfigureForm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ConfigurationEvent extends NodeExtension implements EmbeddedPacketExtension {
    private final FilledConfigureForm form;

    public ConfigurationEvent(String str) {
        this(str, null);
    }

    public ConfigurationEvent(String str, FilledConfigureForm filledConfigureForm) {
        super(PubSubElementType.CONFIGURATION, str);
        this.form = filledConfigureForm;
    }

    public FilledConfigureForm getConfiguration() {
        return this.form;
    }

    @Override // org.jivesoftware.smackx.pubsub.EmbeddedPacketExtension
    public List<ExtensionElement> getExtensions() {
        return getConfiguration() == null ? Collections.EMPTY_LIST : Arrays.asList(getConfiguration().getDataForm());
    }
}
