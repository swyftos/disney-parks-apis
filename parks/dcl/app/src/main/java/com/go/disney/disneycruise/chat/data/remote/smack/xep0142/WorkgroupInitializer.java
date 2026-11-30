package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import kotlin.Metadata;
import org.jivesoftware.smack.initializer.UrlInitializer;

/* JADX INFO: compiled from: WorkgroupInitializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupInitializer;", "Lorg/jivesoftware/smack/initializer/UrlInitializer;", "<init>", "()V", "getProvidersUri", "", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkgroupInitializer extends UrlInitializer {
    @Override // org.jivesoftware.smack.initializer.UrlInitializer
    protected String getProvidersUri() {
        return "classpath:org.jivesoftware.smack.legacy/workgroup.providers";
    }
}
