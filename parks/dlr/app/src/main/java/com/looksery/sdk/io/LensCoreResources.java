package com.looksery.sdk.io;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.looksery.sdk.LensResource;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
public class LensCoreResources {
    private static final int CONTENT_LENGTH_INDEX = 2;
    private static final boolean DEBUG = false;
    private static final int FD_INDEX = 0;
    private static final int RESOURCE_TYPE_UNKNOWN = -1;
    private static final int RESULT_VECTOR_ELEMENT_COUNT = 3;
    private static final int START_POSITION_INDEX = 1;
    private static final String TAG = "LensCoreResources";
    private static volatile DefaultResourceResolver defaultResourceResolver;
    private static final int RESOURCE_TYPE_REGULAR_FILE = HierarchicalResourceResolver.NodeType.RegularFile.ordinal();
    private static final int RESOURCE_TYPE_DIRECTORY = HierarchicalResourceResolver.NodeType.Directory.ordinal();
    private static final ResolverOperation<AssetFileDescriptor> OPEN_FD_OPERATION = new ResolverOperation<AssetFileDescriptor>() { // from class: com.looksery.sdk.io.LensCoreResources.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.looksery.sdk.io.LensCoreResources.ResolverOperation
        public AssetFileDescriptor apply(ResourceResolver resourceResolver, Uri uri) {
            return resourceResolver.openResourceFd(uri);
        }
    };
    private static final ResolverOperation<InputStream> OPEN_OPERATION = new ResolverOperation<InputStream>() { // from class: com.looksery.sdk.io.LensCoreResources.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.looksery.sdk.io.LensCoreResources.ResolverOperation
        public InputStream apply(ResourceResolver resourceResolver, Uri uri) {
            return resourceResolver.openResource(uri);
        }
    };
    private static final ResolverOperation<HierarchicalResourceResolver.NodeType> NODE_TYPE_OPERATION = new ResolverOperation<HierarchicalResourceResolver.NodeType>() { // from class: com.looksery.sdk.io.LensCoreResources.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.looksery.sdk.io.LensCoreResources.ResolverOperation
        public HierarchicalResourceResolver.NodeType apply(ResourceResolver resourceResolver, Uri uri) throws IOException {
            if (resourceResolver instanceof HierarchicalResourceResolver) {
                return ((HierarchicalResourceResolver) resourceResolver).nodeType(uri);
            }
            throw new IOException("Resolver " + resourceResolver + " doesn't support tree operations");
        }
    };
    private static final ResolverOperation<String[]> LIST_CHILD_NODES_OPERATION = new ResolverOperation<String[]>() { // from class: com.looksery.sdk.io.LensCoreResources.4
        @Override // com.looksery.sdk.io.LensCoreResources.ResolverOperation
        public String[] apply(ResourceResolver resourceResolver, Uri uri) throws IOException {
            if (resourceResolver instanceof HierarchicalResourceResolver) {
                return ((HierarchicalResourceResolver) resourceResolver).childNamesForNode(uri);
            }
            throw new IOException("Resolver " + resourceResolver + " doesn't support tree operations");
        }
    };
    private static final Map<String, CopyOnWriteArrayList<ResolverContainer>> CHAINS = new HashMap();
    private static final ResourceResolver RESOLVER_IMPL = new ResourceResolver() { // from class: com.looksery.sdk.io.LensCoreResources.5
        @Override // com.looksery.sdk.io.ResourceResolver
        public InputStream openResource(Uri uri) {
            return LensCoreResources.openResourceImpl(uri);
        }

        @Override // com.looksery.sdk.io.ResourceResolver
        public AssetFileDescriptor openResourceFd(Uri uri) {
            return LensCoreResources.openResourceFdImpl(uri);
        }
    };
    private static volatile boolean isInitialized = false;

    /* JADX INFO: renamed from: com.looksery.sdk.io.LensCoreResources$7, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$looksery$sdk$io$LensCoreResources$Chaining;

        static {
            int[] iArr = new int[Chaining.values().length];
            $SwitchMap$com$looksery$sdk$io$LensCoreResources$Chaining = iArr;
            try {
                iArr[Chaining.HEAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$looksery$sdk$io$LensCoreResources$Chaining[Chaining.TAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum Chaining {
        HEAD,
        TAIL
    }

    public static class ResolverContainer {
        final ResourceResolver resolver;

        private ResolverContainer(ResourceResolver resourceResolver) {
            this.resolver = resourceResolver;
        }
    }

    public interface ResolverOperation<T> {
        T apply(ResourceResolver resourceResolver, Uri uri);
    }

    private static <R> R applyOperationToResolverChain(Uri uri, ResolverOperation<R> resolverOperation) throws IOException {
        CopyOnWriteArrayList<ResolverContainer> chain = getChain(uri.getScheme());
        if (chain.isEmpty()) {
            throw new IOException("Empty chain for \"" + uri.getScheme() + "\"");
        }
        Iterator<ResolverContainer> it = chain.iterator();
        IOException e = null;
        while (it.hasNext()) {
            try {
                return resolverOperation.apply(it.next().resolver, uri);
            } catch (IOException e2) {
                e = e2;
            }
        }
        throw new IOException("Failed to apply operation " + resolverOperation + " to " + uri, e);
    }

    public static Closeable chainResolverForScheme(String str, ResourceResolver resourceResolver, Chaining chaining) {
        final CopyOnWriteArrayList<ResolverContainer> chain = getChain(str);
        final ResolverContainer resolverContainer = new ResolverContainer(resourceResolver);
        synchronized (chain) {
            try {
                int i = AnonymousClass7.$SwitchMap$com$looksery$sdk$io$LensCoreResources$Chaining[chaining.ordinal()];
                if (i == 1) {
                    chain.add(0, resolverContainer);
                } else if (i == 2) {
                    chain.add(resolverContainer);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new Closeable() { // from class: com.looksery.sdk.io.LensCoreResources.6
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (chain) {
                    chain.remove(resolverContainer);
                }
            }
        };
    }

    private static void closeQuietly(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    private static int describeResourceForNative(String str) {
        HierarchicalResourceResolver.NodeType nodeType;
        byte b;
        Uri uri = Uri.parse(str);
        try {
            String str2 = uri.getScheme() + ':';
            int iHashCode = str2.hashCode();
            if (iHashCode != -1408208054) {
                if (iHashCode != 3496858) {
                    if (iHashCode == 97434174 && str2.equals("file:")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                } else if (str2.equals(LensResource.SOURCE_ANDROID_RESOURCE)) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str2.equals("asset:")) {
                b = 1;
            } else {
                b = -1;
            }
            nodeType = (b == 0 || b == 1 || b == 2) ? defaultResourceResolver.nodeType(uri) : (HierarchicalResourceResolver.NodeType) applyOperationToResolverChain(uri, NODE_TYPE_OPERATION);
        } catch (IOException unused) {
            nodeType = null;
        }
        if (nodeType != null) {
            return nodeType.ordinal();
        }
        return -1;
    }

    private static int[] detachDescriptor(AssetFileDescriptor assetFileDescriptor) {
        int iDetachFd = assetFileDescriptor.getParcelFileDescriptor().detachFd();
        long startOffset = assetFileDescriptor.getStartOffset();
        long declaredLength = assetFileDescriptor.getDeclaredLength();
        try {
            assetFileDescriptor.close();
        } catch (IOException unused) {
        }
        if (startOffset >= 0 && startOffset <= 2147483647L && declaredLength <= 2147483647L) {
            if (declaredLength != -1 || startOffset == 0) {
                return new int[]{iDetachFd, (int) startOffset, declaredLength == -1 ? -1 : (int) declaredLength};
            }
            throw new RuntimeException("UNKNOWN_LENGTH requires offset to be 0L");
        }
        throw new RuntimeException("offset and/or length values exceed supported range: offset: " + startOffset + ", length: " + declaredLength);
    }

    private static CopyOnWriteArrayList<ResolverContainer> getChain(String str) {
        CopyOnWriteArrayList<ResolverContainer> copyOnWriteArrayList;
        Map<String, CopyOnWriteArrayList<ResolverContainer>> map = CHAINS;
        synchronized (map) {
            try {
                copyOnWriteArrayList = map.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    map.put(str, copyOnWriteArrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return copyOnWriteArrayList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    private static String[] getChildNodeNamesForNative(String str) {
        byte b;
        Uri uri = Uri.parse(str);
        try {
            String str2 = uri.getScheme() + ':';
            int iHashCode = str2.hashCode();
            if (iHashCode != -1408208054) {
                if (iHashCode != 3496858) {
                    if (iHashCode == 97434174 && str2.equals("file:")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                } else if (str2.equals(LensResource.SOURCE_ANDROID_RESOURCE)) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str2.equals("asset:")) {
                b = 1;
            } else {
                b = -1;
            }
            return (b == 0 || b == 1 || b == 2) ? defaultResourceResolver.childNamesForNode(uri) : (String[]) applyOperationToResolverChain(uri, LIST_CHILD_NODES_OPERATION);
        } catch (IOException unused) {
            return null;
        }
    }

    public static ResourceResolver getResolver() {
        return RESOLVER_IMPL;
    }

    public static synchronized void initializeOnce(Context context) {
        if (isInitialized) {
            return;
        }
        defaultResourceResolver = new DefaultResourceResolver(context.getAssets(), context.getResources());
        CompressedLensResolver compressedLensResolver = new CompressedLensResolver();
        chainResolverForScheme(compressedLensResolver.getScheme(), compressedLensResolver, Chaining.HEAD);
        isInitialized = true;
    }

    private static Object openForNative(String str) {
        InputStream inputStreamOpenForNativeAsInputStream;
        Uri uri = Uri.parse(str);
        try {
            return openForNativeAsFd(uri);
        } catch (IOException unused) {
            try {
                inputStreamOpenForNativeAsInputStream = openForNativeAsInputStream(uri);
                try {
                    if (inputStreamOpenForNativeAsInputStream.available() <= 0) {
                        LogInstrumentation.w(TAG, "openForNative: input stream has no available data: resource: " + str + ", stream: " + inputStreamOpenForNativeAsInputStream);
                    }
                    return inputStreamOpenForNativeAsInputStream.markSupported() ? inputStreamOpenForNativeAsInputStream : new BufferedInputStream(inputStreamOpenForNativeAsInputStream);
                } catch (IOException e) {
                    e = e;
                    if (inputStreamOpenForNativeAsInputStream == null) {
                        return null;
                    }
                    LogInstrumentation.w(TAG, "openForNative: inoperable stream: " + inputStreamOpenForNativeAsInputStream, e);
                    closeQuietly(inputStreamOpenForNativeAsInputStream);
                    return null;
                }
            } catch (IOException e2) {
                e = e2;
                inputStreamOpenForNativeAsInputStream = null;
            }
        }
    }

    private static int[] openForNativeAsFd(Uri uri) {
        return detachDescriptor(openResourceFdImpl(uri));
    }

    private static InputStream openForNativeAsInputStream(Uri uri) {
        InputStream inputStreamOpenResourceImpl = openResourceImpl(uri);
        if (inputStreamOpenResourceImpl.markSupported()) {
            return inputStreamOpenResourceImpl;
        }
        throw new IllegalStateException("Provided stream must be rewindable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AssetFileDescriptor openResourceFdImpl(Uri uri) {
        String str = uri.getScheme() + ':';
        str.getClass();
        switch (str) {
            case "asset:":
            case "res:":
            case "file:":
                return defaultResourceResolver.openResourceFd(uri);
            default:
                return (AssetFileDescriptor) applyOperationToResolverChain(uri, OPEN_FD_OPERATION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream openResourceImpl(Uri uri) {
        String str = uri.getScheme() + ':';
        str.getClass();
        switch (str) {
            case "asset:":
            case "res:":
            case "file:":
                return defaultResourceResolver.openResource(uri);
            default:
                return (InputStream) applyOperationToResolverChain(uri, OPEN_OPERATION);
        }
    }

    public static void registerResolverForScheme(String str, ResourceResolver resourceResolver) {
        chainResolverForScheme(str, resourceResolver, Chaining.HEAD);
    }

    public static void unregisterResolverForScheme(String str) {
        getChain(str).clear();
    }
}
