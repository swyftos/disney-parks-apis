package com.disney.wdpro.httpclient;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class HttpClientAdapter {
    private static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(4);

    public abstract Response submit(Request request, Decoder decoder, Encoder encoder, List list, List list2);

    public <T> Future<Response> submitAsync(final Request request, final Decoder decoder, final Encoder encoder, final List<RequestInterceptor> list, final List<ResponseInterceptor> list2) {
        return EXECUTOR.submit(new Callable() { // from class: com.disney.wdpro.httpclient.HttpClientAdapter.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.util.concurrent.Callable
            public Response call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                Response responseSubmit = HttpClientAdapter.this.submit(request, decoder, encoder, list, list2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return responseSubmit;
            }

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                Response responseCall = call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return responseCall;
            }
        });
    }
}
