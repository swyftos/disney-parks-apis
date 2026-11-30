package com.disney.wdpro.midichlorian;

import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public interface ExceptionAwareEvent {

    public static final class DefaultExceptionAwareEvent implements ExceptionAwareEvent {
        private Throwable exception;

        DefaultExceptionAwareEvent(Throwable th) {
            this.exception = th;
        }

        public Throwable getException() {
            return this.exception;
        }

        @Override // com.disney.wdpro.midichlorian.ExceptionAwareEvent
        public void setException(Throwable th) {
            throw new UnsupportedOperationException("setException is not supported on DefaultExceptionAwareEvent.");
        }
    }

    public static final class Factory {
        private Factory() {
        }

        public static ExceptionAwareEvent createExceptionEvent(Class<?> cls) {
            p.t(cls, "the type cannot be null");
            try {
                return (ExceptionAwareEvent) cls.newInstance();
            } catch (Exception e) {
                cls.getName();
                return new DefaultExceptionAwareEvent(e);
            }
        }
    }

    void setException(Throwable th);
}
