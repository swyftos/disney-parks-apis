package org.picocontainer.visitors;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import org.picocontainer.PicoException;
import org.picocontainer.PicoVisitor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public abstract class AbstractPicoVisitor implements PicoVisitor {
    private boolean traversal;

    @Override // org.picocontainer.PicoVisitor
    public Object traverse(final Object obj) {
        this.traversal = true;
        Object objDoPrivileged = AccessController.doPrivileged((PrivilegedAction<Object>) new PrivilegedAction() { // from class: org.picocontainer.visitors.AbstractPicoVisitor.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    return obj.getClass().getMethod("accept", PicoVisitor.class);
                } catch (NoSuchMethodException e) {
                    return e;
                }
            }
        });
        try {
            try {
                try {
                    if (objDoPrivileged instanceof NoSuchMethodException) {
                        throw ((NoSuchMethodException) objDoPrivileged);
                    }
                    ((Method) objDoPrivileged).invoke(obj, this);
                    Class cls = Void.TYPE;
                    this.traversal = false;
                    return cls;
                } catch (InvocationTargetException e) {
                    Throwable targetException = e.getTargetException();
                    if (targetException instanceof RuntimeException) {
                        throw ((RuntimeException) targetException);
                    }
                    if (targetException instanceof Error) {
                        throw ((Error) targetException);
                    }
                    this.traversal = false;
                    throw new IllegalArgumentException(obj.getClass().getName() + " is not a valid type for traversal");
                }
            } catch (IllegalAccessException | NoSuchMethodException unused) {
                this.traversal = false;
                throw new IllegalArgumentException(obj.getClass().getName() + " is not a valid type for traversal");
            }
        } catch (Throwable th) {
            this.traversal = false;
            throw th;
        }
    }

    protected void checkTraversal() {
        if (!this.traversal) {
            throw new PicoVisitorTraversalException(this);
        }
    }

    public static class PicoVisitorTraversalException extends PicoException {
        public PicoVisitorTraversalException(PicoVisitor picoVisitor) {
            super("Traversal for PicoVisitor of type " + picoVisitor.getClass().getName() + " must start with the visitor's traverse method");
        }
    }
}
