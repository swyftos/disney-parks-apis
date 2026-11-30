package com.adobe.marketing.mobile.assurance.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class l0 extends h0<k> {
    static final int j = (int) Math.floor(24576.0d);
    static final int k = (int) Math.floor(11520.0d);
    private final f0 f;
    private final c g;
    private final a h;
    private volatile boolean i;

    @Instrumented
    static class a {
        private final int a;

        a(int i) {
            this.a = i;
        }

        public List<k> a(k kVar) {
            if (kVar == null) {
                return Collections.EMPTY_LIST;
            }
            if (kVar.e() == null) {
                ed.t.f("Assurance", "OutboundEventQueueWorker", "Cannot chunk event: %s with an empty payload!", kVar.a);
                return Collections.singletonList(kVar);
            }
            String str = "UTF-8";
            byte[] bytes = JSONObjectInstrumentation.toString(new JSONObject(kVar.e())).getBytes(Charset.forName("UTF-8"));
            if (bytes.length < this.a) {
                return Collections.singletonList(kVar);
            }
            ArrayList arrayList = new ArrayList();
            double dCeil = Math.ceil(((double) bytes.length) / ((double) this.a));
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            byte[] bArr = new byte[this.a];
            try {
                String string = UUID.randomUUID().toString();
                int i = 0;
                int i2 = 0;
                while (true) {
                    int i3 = byteArrayInputStream.read(bArr);
                    if (i3 == -1) {
                        return arrayList;
                    }
                    HashMap map = new HashMap();
                    String str2 = str;
                    map.put("chunkData", new String(bArr, i, i3, Charset.forName(str2)));
                    HashMap map2 = new HashMap();
                    map2.put("chunkId", string);
                    map2.put("chunkTotal", Integer.valueOf((int) dCeil));
                    int i4 = i2 + 1;
                    map2.put("chunkSequenceNumber", Integer.valueOf(i2));
                    arrayList.add(new k(kVar.b, kVar.c, map2, map, kVar.f));
                    str = str2;
                    i2 = i4;
                    i = 0;
                }
            } catch (IOException e) {
                ed.t.f("Assurance", "OutboundEventQueueWorker", "Failed to chunk event with ID: %s. Exception: %s", kVar.a, e.getMessage());
                return Collections.EMPTY_LIST;
            }
        }
    }

    l0(ExecutorService executorService, f0 f0Var, c cVar) {
        this(executorService, f0Var, cVar, new LinkedBlockingQueue(), new a(k));
    }

    private void k(k kVar) {
        if (kVar == null) {
            ed.t.b("Assurance", "OutboundEventQueueWorker", "Cannot send null event.", new Object[0]);
            return;
        }
        try {
            byte[] bytes = kVar.d().getBytes(Charset.forName("UTF-8"));
            if (bytes.length < j) {
                this.f.q(bytes);
                return;
            }
            if (kVar.e() == null) {
                ed.t.f("Assurance", "OutboundEventQueueWorker", "Cannot send eventId: %s that exceeds permitted limitbut has an empty payload!", kVar.a);
                return;
            }
            Iterator<k> it = this.h.a(kVar).iterator();
            while (it.hasNext()) {
                this.f.q(it.next().d().getBytes(Charset.forName("UTF-8")));
            }
        } catch (UnsupportedCharsetException e) {
            ed.t.b("Assurance", "OutboundEventQueueWorker", String.format("UnsupportedCharsetException while converting Assurance event object to bytes representation: %s", e.getLocalizedMessage()), new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.h0
    protected boolean a() {
        f0 f0Var;
        return this.i && (f0Var = this.f) != null && f0Var.l() == f0.c.OPEN;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.h0
    protected void d() {
        j();
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.h0
    void g() {
        super.g();
        this.i = false;
    }

    void h() {
        this.i = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.adobe.marketing.mobile.assurance.internal.h0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void b(k kVar) {
        k(kVar);
    }

    void j() {
        if (this.i) {
            return;
        }
        ed.t.a("Assurance", "OutboundEventQueueWorker", "Sending client info event to Assurance", new Object[0]);
        k(new k("client", this.g.c()));
    }

    void l() {
        this.i = true;
        e();
    }

    l0(ExecutorService executorService, f0 f0Var, c cVar, LinkedBlockingQueue<k> linkedBlockingQueue, a aVar) {
        super(executorService, linkedBlockingQueue);
        this.f = f0Var;
        this.g = cVar;
        this.h = aVar;
        this.i = false;
    }
}
