package org.picocontainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public interface PicoVisitor {
    public static final boolean ABORT_TRAVERSAL = false;
    public static final boolean CONTINUE_TRAVERSAL = true;

    Object traverse(Object obj);

    void visitComponentAdapter(ComponentAdapter<?> componentAdapter);

    void visitComponentFactory(ComponentFactory componentFactory);

    boolean visitContainer(PicoContainer picoContainer);

    void visitParameter(Parameter parameter);
}
