package com.disney.messaging.mobile.android.lib.util;

import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class OutdatedGuestException extends Exception {
    public OutdatedGuestException(Response<?> response) {
        super("Provided If-Match header did not match the server's");
    }
}
