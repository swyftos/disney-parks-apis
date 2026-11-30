package com.disney.wdpro.httpclient;

import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ServerError {

    @SerializedName("error")
    private String errorMessage;
    private List<Error> errors = Collections.EMPTY_LIST;

    public static class Error {
        static /* synthetic */ String access$000(Error error) {
            throw null;
        }

        static /* synthetic */ String access$100(Error error) {
            throw null;
        }
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public List getErrors() {
        return this.errors;
    }

    void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<Error> it = this.errors.iterator();
        while (it.hasNext()) {
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$.ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            sb.append(String.format(Locale.US, "Error - type: %s - message: %s", Error.access$000(null), Error.access$100(null)));
        }
        return sb.toString();
    }
}
