package com.disney.wdpro.facialpass.compression;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.disney.wdpro.facialpass.Utils.ImageUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DisneyCompressor implements Handler.Callback {
    private static final int LEAST_COMPRESS_SIZE = 100;
    private static final int MSG_COMPRESS_ERROR = 2;
    private static final int MSG_COMPRESS_START = 1;
    private static final int MSG_COMPRESS_SUCCESS = 0;
    private OnCompressListener compressListener;
    private boolean focusAlpha;
    private Handler handler;
    private int imageQuality;
    private int leastCompressSize;
    private List<InputStreamProvider> streamProviders;

    public static class Builder {
        private OnCompressListener compressListener;
        private Context context;
        private boolean focusAlpha;
        private int imageQuality;
        private int leastCompressSize = 100;
        private List<InputStreamProvider> streamProviders = new ArrayList();

        Builder(Context context) {
            this.context = context;
        }

        private DisneyCompressor build() {
            return new DisneyCompressor(this);
        }

        public void compress() {
            build().compress(this.context);
        }

        public List<File> getCompressedFiles() throws IOException {
            return build().getCompressedFiles(this.context);
        }

        public Builder ignoreBySize(int i) {
            this.leastCompressSize = i;
            return this;
        }

        public Builder load(final Uri uri) {
            this.streamProviders.add(new InputStreamProvider() { // from class: com.disney.wdpro.facialpass.compression.DisneyCompressor.Builder.4
                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public String getName() {
                    return null;
                }

                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public String getPath() {
                    return uri.getPath();
                }

                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public InputStream open() throws IOException {
                    return Builder.this.context.getContentResolver().openInputStream(uri);
                }
            });
            return this;
        }

        public Builder load(InputStreamProvider inputStreamProvider) {
            this.streamProviders.add(inputStreamProvider);
            return this;
        }

        public Builder load(final File file) {
            this.streamProviders.add(new InputStreamProvider() { // from class: com.disney.wdpro.facialpass.compression.DisneyCompressor.Builder.1
                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public String getName() {
                    return file.getName();
                }

                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public String getPath() {
                    return file.getAbsolutePath();
                }

                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public InputStream open() throws IOException {
                    return new FileInputStream(file);
                }
            });
            return this;
        }

        public Builder load(final File file, final String str, final String str2) {
            this.streamProviders.add(new InputStreamProvider() { // from class: com.disney.wdpro.facialpass.compression.DisneyCompressor.Builder.2
                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public String getName() {
                    return str2;
                }

                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public String getPath() {
                    return str;
                }

                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public InputStream open() throws IOException {
                    return new FileInputStream(file);
                }
            });
            return this;
        }

        public Builder load(final String str) {
            this.streamProviders.add(new InputStreamProvider() { // from class: com.disney.wdpro.facialpass.compression.DisneyCompressor.Builder.3
                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public String getName() {
                    return null;
                }

                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public String getPath() {
                    return str;
                }

                @Override // com.disney.wdpro.facialpass.compression.InputStreamProvider
                public InputStream open() throws IOException {
                    return new FileInputStream(str);
                }
            });
            return this;
        }

        public <T> Builder load(List<T> list) {
            for (T t : list) {
                if (t instanceof String) {
                    load((String) t);
                } else if (t instanceof File) {
                    load((File) t);
                } else {
                    if (!(t instanceof Uri)) {
                        throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                    }
                    load((Uri) t);
                }
            }
            return this;
        }

        public Builder putGear(int i) {
            return this;
        }

        public Builder setCompressListener(OnCompressListener onCompressListener) {
            this.compressListener = onCompressListener;
            return this;
        }

        public Builder setFocusAlpha(boolean z) {
            this.focusAlpha = z;
            return this;
        }

        public Builder setImageQuality(int i) {
            this.imageQuality = i;
            return this;
        }
    }

    private DisneyCompressor(Builder builder) {
        this.focusAlpha = builder.focusAlpha;
        this.imageQuality = builder.imageQuality;
        this.streamProviders = builder.streamProviders;
        this.compressListener = builder.compressListener;
        this.leastCompressSize = builder.leastCompressSize;
        this.handler = new Handler(Looper.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File compress(Context context, InputStreamProvider inputStreamProvider) throws IOException {
        File imageFile = ImageUtils.getImageFile(inputStreamProvider.getPath(), inputStreamProvider.getName());
        return CompressEngine.needCompress(this.leastCompressSize, imageFile) ? new CompressEngine(inputStreamProvider, imageFile, this.focusAlpha, this.imageQuality).compress() : imageFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void compress(final Context context) {
        List<InputStreamProvider> list = this.streamProviders;
        if (list == null || (list.size() == 0 && this.compressListener != null)) {
            this.compressListener.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<InputStreamProvider> it = this.streamProviders.iterator();
        while (it.hasNext()) {
            final InputStreamProvider next = it.next();
            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.disney.wdpro.facialpass.compression.DisneyCompressor.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        DisneyCompressor.this.handler.sendMessage(DisneyCompressor.this.handler.obtainMessage(1));
                        DisneyCompressor.this.handler.sendMessage(DisneyCompressor.this.handler.obtainMessage(0, DisneyCompressor.this.compress(context, next)));
                    } catch (IOException e) {
                        DisneyCompressor.this.handler.sendMessage(DisneyCompressor.this.handler.obtainMessage(2, e));
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            it.remove();
        }
    }

    private File getCompressedFile(InputStreamProvider inputStreamProvider, Context context) throws IOException {
        return new CompressEngine(inputStreamProvider, ImageUtils.getImageFile(inputStreamProvider.getPath(), inputStreamProvider.getName()), this.focusAlpha, this.imageQuality).compress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<File> getCompressedFiles(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<InputStreamProvider> it = this.streamProviders.iterator();
        while (it.hasNext()) {
            arrayList.add(compress(context, it.next()));
            it.remove();
        }
        return arrayList;
    }

    public static Builder with(Context context) {
        return new Builder(context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        OnCompressListener onCompressListener = this.compressListener;
        if (onCompressListener == null) {
            return false;
        }
        int i = message.what;
        if (i == 0) {
            onCompressListener.onSuccess((File) message.obj);
        } else if (i == 1) {
            onCompressListener.onStart();
        } else if (i == 2) {
            onCompressListener.onError((Throwable) message.obj);
        }
        return false;
    }
}
