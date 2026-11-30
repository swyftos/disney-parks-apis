package com.newrelic.agent.android.stores;

import android.content.Context;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadStore;
import com.newrelic.com.google.gson.e;
import com.newrelic.com.google.gson.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SharedPrefsPayloadStore extends SharedPrefsStore implements PayloadStore<Payload> {
    public static final String STORE_FILE = "NRPayloadStore";

    public SharedPrefsPayloadStore(Context context) {
        this(context, STORE_FILE);
    }

    private String toJsonString(Payload payload) {
        n nVar = new n();
        nVar.t("payload", payload.asJsonMeta());
        nVar.t("encodedPayload", encodePayload(payload));
        return nVar.toString();
    }

    protected byte[] decodePayload(String str) {
        return decodeStringToBytes(str);
    }

    protected String decodePayloadToString(byte[] bArr) {
        return decodeBytesToString(bArr);
    }

    protected String encodePayload(Payload payload) {
        return encodeBytes(payload.getBytes());
    }

    @Override // com.newrelic.agent.android.stores.SharedPrefsStore, com.newrelic.agent.android.analytics.AnalyticsAttributeStore, com.newrelic.agent.android.payload.PayloadStore
    public List<Payload> fetchAll() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : super.fetchAll()) {
            try {
                if (obj instanceof String) {
                    n nVar = (n) new e().j((String) obj, n.class);
                    Payload payload = (Payload) new e().j(nVar.u("payload").j(), Payload.class);
                    payload.putBytes(decodePayload(nVar.u("encodedPayload").toString()));
                    arrayList.add(payload);
                } else if (obj instanceof HashSet) {
                    Iterator it = ((HashSet) obj).iterator();
                    ((Payload) new e().j((String) it.next(), Payload.class)).putBytes(decodePayload((String) it.next()));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    public SharedPrefsPayloadStore(Context context, String str) {
        super(context, str);
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public void delete(Payload payload) {
        super.delete(payload.getUuid());
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public boolean store(Payload payload) {
        return super.store(payload.getUuid(), toJsonString(payload));
    }
}
