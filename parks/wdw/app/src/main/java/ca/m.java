package ca;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: loaded from: classes13.dex */
public class m implements WebMessageBoundaryInterface {
    private static final String[] a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    private static ba.c[] a(InvocationHandler[] invocationHandlerArr) {
        ba.c[] cVarArr = new ba.c[invocationHandlerArr.length];
        for (int i = 0; i < invocationHandlerArr.length; i++) {
            cVarArr[i] = new o(invocationHandlerArr[i]);
        }
        return cVarArr;
    }

    public static ba.b b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        ba.c[] cVarArrA = a(webMessageBoundaryInterface.getPorts());
        if (!r.C.c()) {
            return new ba.b(webMessageBoundaryInterface.getData(), cVarArrA);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) fq0.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new ba.b(webMessagePayloadBoundaryInterface.getAsString(), cVarArrA);
        }
        if (type != 1) {
            return null;
        }
        return new ba.b(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), cVarArrA);
    }
}
