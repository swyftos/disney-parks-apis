package com.disney.wdpro.photopassdownloads.domain.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: TerminalError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "", "InsufficientStorage", "Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError$InsufficientStorage;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TerminalError {

    /* JADX INFO: compiled from: TerminalError.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError$InsufficientStorage;", "Lcom/disney/wdpro/photopassdownloads/domain/model/TerminalError;", "", "requiredBytes", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getRequiredBytes", "()J", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InsufficientStorage implements TerminalError {
        private final long requiredBytes;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InsufficientStorage) && this.requiredBytes == ((InsufficientStorage) other).requiredBytes;
        }

        public int hashCode() {
            return Long.hashCode(this.requiredBytes);
        }

        public String toString() {
            return "InsufficientStorage(requiredBytes=" + this.requiredBytes + ")";
        }

        public InsufficientStorage(long j) {
            this.requiredBytes = j;
        }

        public final long getRequiredBytes() {
            return this.requiredBytes;
        }
    }
}
