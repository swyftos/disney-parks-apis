package com.disney.wdpro.midichlorian;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ExceptionAwareEvent {
    void setException(Throwable th);

    public static final class DefaultExceptionAwareEvent implements ExceptionAwareEvent {
        private Throwable exception;

        DefaultExceptionAwareEvent(Throwable th) {
            this.exception = th;
        }

        @Override // com.disney.wdpro.midichlorian.ExceptionAwareEvent
        public void setException(Throwable th) {
            throw new UnsupportedOperationException("setException is not supported on DefaultExceptionAwareEvent.");
        }

        public Throwable getException() {
            return this.exception;
        }
    }

    public static final class Factory {
        private Factory() {
        }

        public static ExceptionAwareEvent createExceptionEvent(Class<?> cls) {
            Preconditions.checkNotNull(cls, "the type cannot be null");
            try {
                return (ExceptionAwareEvent) cls.newInstance();
            } catch (Exception e) {
                DLog.w(e, "Trying to create an instance of %s, Exception Aware Events should provide default constructor", cls.getName());
                return new DefaultExceptionAwareEvent(e);
            }
        }
    }
}
