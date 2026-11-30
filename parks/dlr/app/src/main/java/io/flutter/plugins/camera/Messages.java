package io.flutter.plugins.camera;

import android.util.Log;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Messages {

    public interface CameraApi {
        static /* synthetic */ void A(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            cameraApi.setFlashMode((PlatformFlashMode) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.3
                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        static /* synthetic */ void B(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.startImageStream();
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void C(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.initialize((PlatformImageFormatGroup) ((ArrayList) obj).get(0));
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void a(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, cameraApi.getMinZoomLevel());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void b(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.stopImageStream();
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void c(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.pauseVideoRecording();
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void d(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.setDescriptionWhileRecording((String) ((ArrayList) obj).get(0));
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void e(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.resumePreview();
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void f(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, cameraApi.getMaxZoomLevel());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void g(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.unlockCaptureOrientation();
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static MessageCodec<Object> getCodec() {
            return PigeonCodec.INSTANCE;
        }

        static /* synthetic */ void h(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.dispose();
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void i(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.resumeVideoRecording();
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void j(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.setFocusMode((PlatformFocusMode) ((ArrayList) obj).get(0));
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void k(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            cameraApi.setZoomLevel((Double) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.8
                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        static /* synthetic */ void l(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            cameraApi.setExposureMode((PlatformExposureMode) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.4
                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        static /* synthetic */ void m(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            cameraApi.takePicture(new Result<String>() { // from class: io.flutter.plugins.camera.Messages.CameraApi.2
                @Override // io.flutter.plugins.camera.Messages.Result
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.camera.Messages.Result
                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        static /* synthetic */ void n(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            cameraApi.setFocusPoint((PlatformPoint) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.7
                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        static /* synthetic */ void o(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            cameraApi.setExposurePoint((PlatformPoint) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.camera.Messages.CameraApi.5
                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.camera.Messages.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        static /* synthetic */ void p(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, cameraApi.getMinExposureOffset());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void q(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, cameraApi.stopVideoRecording());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void r(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, cameraApi.getMaxExposureOffset());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void s(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.pausePreview();
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static void setUp(BinaryMessenger binaryMessenger, CameraApi cameraApi) {
            setUp(binaryMessenger, Utils.Str.EMPTY_STRING, cameraApi);
        }

        static /* synthetic */ void t(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.setJpegImageQuality((Long) ((ArrayList) obj).get(0));
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void u(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.startVideoRecording((Boolean) ((ArrayList) obj).get(0));
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void v(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            cameraApi.create((String) arrayList2.get(0), (PlatformMediaSettings) arrayList2.get(1), new Result<Long>() { // from class: io.flutter.plugins.camera.Messages.CameraApi.1
                @Override // io.flutter.plugins.camera.Messages.Result
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.camera.Messages.Result
                public void success(Long l) {
                    arrayList.add(0, l);
                    reply.reply(arrayList);
                }
            });
        }

        static /* synthetic */ void w(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, cameraApi.getExposureOffsetStepSize());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void x(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, cameraApi.getAvailableCameras());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        static /* synthetic */ void y(CameraApi cameraApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            cameraApi.setExposureOffset((Double) ((ArrayList) obj).get(0), new Result<Double>() { // from class: io.flutter.plugins.camera.Messages.CameraApi.6
                @Override // io.flutter.plugins.camera.Messages.Result
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.camera.Messages.Result
                public void success(Double d) {
                    arrayList.add(0, d);
                    reply.reply(arrayList);
                }
            });
        }

        static /* synthetic */ void z(CameraApi cameraApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                cameraApi.lockCaptureOrientation((PlatformDeviceOrientation) ((ArrayList) obj).get(0));
                arrayList.add(0, null);
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        void create(String str, PlatformMediaSettings platformMediaSettings, Result<Long> result);

        void dispose();

        List<PlatformCameraDescription> getAvailableCameras();

        Double getExposureOffsetStepSize();

        Double getMaxExposureOffset();

        Double getMaxZoomLevel();

        Double getMinExposureOffset();

        Double getMinZoomLevel();

        void initialize(PlatformImageFormatGroup platformImageFormatGroup);

        void lockCaptureOrientation(PlatformDeviceOrientation platformDeviceOrientation);

        void pausePreview();

        void pauseVideoRecording();

        void resumePreview();

        void resumeVideoRecording();

        void setDescriptionWhileRecording(String str);

        void setExposureMode(PlatformExposureMode platformExposureMode, VoidResult voidResult);

        void setExposureOffset(Double d, Result<Double> result);

        void setExposurePoint(PlatformPoint platformPoint, VoidResult voidResult);

        void setFlashMode(PlatformFlashMode platformFlashMode, VoidResult voidResult);

        void setFocusMode(PlatformFocusMode platformFocusMode);

        void setFocusPoint(PlatformPoint platformPoint, VoidResult voidResult);

        void setJpegImageQuality(Long l);

        void setZoomLevel(Double d, VoidResult voidResult);

        void startImageStream();

        void startVideoRecording(Boolean bool);

        void stopImageStream();

        String stopVideoRecording();

        void takePicture(Result<String> result);

        void unlockCaptureOrientation();

        static void setUp(BinaryMessenger binaryMessenger, String str, final CameraApi cameraApi) {
            String str2;
            if (str.isEmpty()) {
                str2 = Utils.Str.EMPTY_STRING;
            } else {
                str2 = "." + str;
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.getAvailableCameras" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.a0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.x(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.create" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.c0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.v(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.initialize" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.n0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.C(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.dispose" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.o0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.h(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.lockCaptureOrientation" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.p0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.z(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.unlockCaptureOrientation" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.q0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.g(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.takePicture" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.r0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.m(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.startVideoRecording" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.s0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.u(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.stopVideoRecording" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.t0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.q(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.pauseVideoRecording" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.u0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.c(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.resumeVideoRecording" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.l0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.i(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.startImageStream" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.v0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.B(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.stopImageStream" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.w0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.b(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setFlashMode" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.x0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.A(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setExposureMode" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.y0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.l(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setExposurePoint" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.z0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.o(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.getMinExposureOffset" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.a1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.p(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.getMaxExposureOffset" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.b1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.r(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.getExposureOffsetStepSize" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.c1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.w(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setExposureOffset" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.b0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.y(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setFocusMode" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.d0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.j(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setFocusPoint" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.e0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.n(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.getMaxZoomLevel" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.f0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.f(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.getMinZoomLevel" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.g0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.a(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel24.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel25 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setZoomLevel" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel25.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.h0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.k(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel25.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel26 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.pausePreview" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel26.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.i0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.s(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel26.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel27 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.resumePreview" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel27.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.j0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.e(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel27.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel28 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setDescriptionWhileRecording" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel28.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.k0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.d(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel28.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel29 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.camera_android.CameraApi.setJpegImageQuality" + str2, getCodec());
            if (cameraApi != null) {
                basicMessageChannel29.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.camera.m0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.CameraApi.t(this.a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel29.setMessageHandler(null);
            }
        }
    }

    public static class CameraEventApi {
        private final BinaryMessenger binaryMessenger;
        private final String messageChannelSuffix;

        public CameraEventApi(BinaryMessenger binaryMessenger) {
            this(binaryMessenger, Utils.Str.EMPTY_STRING);
        }

        public static /* synthetic */ void a(VoidResult voidResult, String str, Object obj) {
            if (!(obj instanceof List)) {
                voidResult.error(Messages.createConnectionError(str));
                return;
            }
            List list = (List) obj;
            if (list.size() > 1) {
                voidResult.error(new FlutterError((String) list.get(0), (String) list.get(1), list.get(2)));
            } else {
                voidResult.success();
            }
        }

        public static /* synthetic */ void b(VoidResult voidResult, String str, Object obj) {
            if (!(obj instanceof List)) {
                voidResult.error(Messages.createConnectionError(str));
                return;
            }
            List list = (List) obj;
            if (list.size() > 1) {
                voidResult.error(new FlutterError((String) list.get(0), (String) list.get(1), list.get(2)));
            } else {
                voidResult.success();
            }
        }

        public static /* synthetic */ void c(VoidResult voidResult, String str, Object obj) {
            if (!(obj instanceof List)) {
                voidResult.error(Messages.createConnectionError(str));
                return;
            }
            List list = (List) obj;
            if (list.size() > 1) {
                voidResult.error(new FlutterError((String) list.get(0), (String) list.get(1), list.get(2)));
            } else {
                voidResult.success();
            }
        }

        static MessageCodec<Object> getCodec() {
            return PigeonCodec.INSTANCE;
        }

        public void closed(final VoidResult voidResult) {
            final String str = "dev.flutter.pigeon.camera_android.CameraEventApi.closed" + this.messageChannelSuffix;
            new BasicMessageChannel(this.binaryMessenger, str, getCodec()).send(null, new BasicMessageChannel.Reply() { // from class: io.flutter.plugins.camera.e1
                @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
                public final void reply(Object obj) {
                    Messages.CameraEventApi.a(voidResult, str, obj);
                }
            });
        }

        public void error(String str, final VoidResult voidResult) {
            final String str2 = "dev.flutter.pigeon.camera_android.CameraEventApi.error" + this.messageChannelSuffix;
            new BasicMessageChannel(this.binaryMessenger, str2, getCodec()).send(new ArrayList(Collections.singletonList(str)), new BasicMessageChannel.Reply() { // from class: io.flutter.plugins.camera.d1
                @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
                public final void reply(Object obj) {
                    Messages.CameraEventApi.c(voidResult, str2, obj);
                }
            });
        }

        public void initialized(PlatformCameraState platformCameraState, final VoidResult voidResult) {
            final String str = "dev.flutter.pigeon.camera_android.CameraEventApi.initialized" + this.messageChannelSuffix;
            new BasicMessageChannel(this.binaryMessenger, str, getCodec()).send(new ArrayList(Collections.singletonList(platformCameraState)), new BasicMessageChannel.Reply() { // from class: io.flutter.plugins.camera.f1
                @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
                public final void reply(Object obj) {
                    Messages.CameraEventApi.b(voidResult, str, obj);
                }
            });
        }

        public CameraEventApi(BinaryMessenger binaryMessenger, String str) {
            String str2;
            this.binaryMessenger = binaryMessenger;
            if (str.isEmpty()) {
                str2 = Utils.Str.EMPTY_STRING;
            } else {
                str2 = "." + str;
            }
            this.messageChannelSuffix = str2;
        }
    }

    public static class CameraGlobalEventApi {
        private final BinaryMessenger binaryMessenger;
        private final String messageChannelSuffix;

        public CameraGlobalEventApi(BinaryMessenger binaryMessenger) {
            this(binaryMessenger, Utils.Str.EMPTY_STRING);
        }

        public static /* synthetic */ void a(VoidResult voidResult, String str, Object obj) {
            if (!(obj instanceof List)) {
                voidResult.error(Messages.createConnectionError(str));
                return;
            }
            List list = (List) obj;
            if (list.size() > 1) {
                voidResult.error(new FlutterError((String) list.get(0), (String) list.get(1), list.get(2)));
            } else {
                voidResult.success();
            }
        }

        static MessageCodec<Object> getCodec() {
            return PigeonCodec.INSTANCE;
        }

        public void deviceOrientationChanged(PlatformDeviceOrientation platformDeviceOrientation, final VoidResult voidResult) {
            final String str = "dev.flutter.pigeon.camera_android.CameraGlobalEventApi.deviceOrientationChanged" + this.messageChannelSuffix;
            new BasicMessageChannel(this.binaryMessenger, str, getCodec()).send(new ArrayList(Collections.singletonList(platformDeviceOrientation)), new BasicMessageChannel.Reply() { // from class: io.flutter.plugins.camera.g1
                @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
                public final void reply(Object obj) {
                    Messages.CameraGlobalEventApi.a(voidResult, str, obj);
                }
            });
        }

        public CameraGlobalEventApi(BinaryMessenger binaryMessenger, String str) {
            String str2;
            this.binaryMessenger = binaryMessenger;
            if (str.isEmpty()) {
                str2 = Utils.Str.EMPTY_STRING;
            } else {
                str2 = "." + str;
            }
            this.messageChannelSuffix = str2;
        }
    }

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    @interface CanIgnoreReturnValue {
    }

    public static class FlutterError extends RuntimeException {
        public final String code;
        public final Object details;

        public FlutterError(String str, String str2, Object obj) {
            super(str2);
            this.code = str;
            this.details = obj;
        }
    }

    public interface NullableResult<T> {
        void error(Throwable th);

        void success(T t);
    }

    private static class PigeonCodec extends StandardMessageCodec {
        public static final PigeonCodec INSTANCE = new PigeonCodec();

        private PigeonCodec() {
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        protected Object readValueOfType(byte b, ByteBuffer byteBuffer) {
            switch (b) {
                case -127:
                    Object value = readValue(byteBuffer);
                    if (value == null) {
                        return null;
                    }
                    return PlatformCameraLensDirection.values()[((Long) value).intValue()];
                case -126:
                    Object value2 = readValue(byteBuffer);
                    if (value2 == null) {
                        return null;
                    }
                    return PlatformDeviceOrientation.values()[((Long) value2).intValue()];
                case -125:
                    Object value3 = readValue(byteBuffer);
                    if (value3 == null) {
                        return null;
                    }
                    return PlatformExposureMode.values()[((Long) value3).intValue()];
                case -124:
                    Object value4 = readValue(byteBuffer);
                    if (value4 == null) {
                        return null;
                    }
                    return PlatformFocusMode.values()[((Long) value4).intValue()];
                case -123:
                    Object value5 = readValue(byteBuffer);
                    if (value5 == null) {
                        return null;
                    }
                    return PlatformResolutionPreset.values()[((Long) value5).intValue()];
                case -122:
                    Object value6 = readValue(byteBuffer);
                    if (value6 == null) {
                        return null;
                    }
                    return PlatformImageFormatGroup.values()[((Long) value6).intValue()];
                case -121:
                    Object value7 = readValue(byteBuffer);
                    if (value7 == null) {
                        return null;
                    }
                    return PlatformFlashMode.values()[((Long) value7).intValue()];
                case -120:
                    return PlatformCameraDescription.fromList((ArrayList) readValue(byteBuffer));
                case -119:
                    return PlatformCameraState.fromList((ArrayList) readValue(byteBuffer));
                case -118:
                    return PlatformSize.fromList((ArrayList) readValue(byteBuffer));
                case -117:
                    return PlatformPoint.fromList((ArrayList) readValue(byteBuffer));
                case -116:
                    return PlatformMediaSettings.fromList((ArrayList) readValue(byteBuffer));
                default:
                    return super.readValueOfType(b, byteBuffer);
            }
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        protected void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            if (obj instanceof PlatformCameraLensDirection) {
                byteArrayOutputStream.write(n36.LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, Integer.valueOf(((PlatformCameraLensDirection) obj).index));
                return;
            }
            if (obj instanceof PlatformDeviceOrientation) {
                byteArrayOutputStream.write(130);
                writeValue(byteArrayOutputStream, Integer.valueOf(((PlatformDeviceOrientation) obj).index));
                return;
            }
            if (obj instanceof PlatformExposureMode) {
                byteArrayOutputStream.write(n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, Integer.valueOf(((PlatformExposureMode) obj).index));
                return;
            }
            if (obj instanceof PlatformFocusMode) {
                byteArrayOutputStream.write(n36.PHONE_MESSAGE_DELIVER_STATUS_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, Integer.valueOf(((PlatformFocusMode) obj).index));
                return;
            }
            if (obj instanceof PlatformResolutionPreset) {
                byteArrayOutputStream.write(n36.CREATIVE_KIT_SHARE_BUTTON_VISIBLE_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, Integer.valueOf(((PlatformResolutionPreset) obj).index));
                return;
            }
            if (obj instanceof PlatformImageFormatGroup) {
                byteArrayOutputStream.write(n36.GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, Integer.valueOf(((PlatformImageFormatGroup) obj).index));
                return;
            }
            if (obj instanceof PlatformFlashMode) {
                byteArrayOutputStream.write(n36.GALLERY_SNAP_CREATE_SERVER_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, Integer.valueOf(((PlatformFlashMode) obj).index));
                return;
            }
            if (obj instanceof PlatformCameraDescription) {
                byteArrayOutputStream.write(n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, ((PlatformCameraDescription) obj).toList());
                return;
            }
            if (obj instanceof PlatformCameraState) {
                byteArrayOutputStream.write(n36.BITMOJI_APP_STICKER_AUTOSUGGEST_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, ((PlatformCameraState) obj).toList());
                return;
            }
            if (obj instanceof PlatformSize) {
                byteArrayOutputStream.write(n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, ((PlatformSize) obj).toList());
            } else if (obj instanceof PlatformPoint) {
                byteArrayOutputStream.write(n36.BITMOJI_APP_STICKER_TAB_OPEN_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, ((PlatformPoint) obj).toList());
            } else if (!(obj instanceof PlatformMediaSettings)) {
                super.writeValue(byteArrayOutputStream, obj);
            } else {
                byteArrayOutputStream.write(n36.BITMOJI_APP_FORGOT_PASSWORD_TAP_FIELD_NUMBER);
                writeValue(byteArrayOutputStream, ((PlatformMediaSettings) obj).toList());
            }
        }
    }

    public static final class PlatformCameraDescription {
        private PlatformCameraLensDirection lensDirection;
        private String name;
        private Long sensorOrientation;

        public static final class Builder {
            private PlatformCameraLensDirection lensDirection;
            private String name;
            private Long sensorOrientation;

            public PlatformCameraDescription build() {
                PlatformCameraDescription platformCameraDescription = new PlatformCameraDescription();
                platformCameraDescription.setName(this.name);
                platformCameraDescription.setLensDirection(this.lensDirection);
                platformCameraDescription.setSensorOrientation(this.sensorOrientation);
                return platformCameraDescription;
            }

            @CanIgnoreReturnValue
            public Builder setLensDirection(PlatformCameraLensDirection platformCameraLensDirection) {
                this.lensDirection = platformCameraLensDirection;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setName(String str) {
                this.name = str;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setSensorOrientation(Long l) {
                this.sensorOrientation = l;
                return this;
            }
        }

        PlatformCameraDescription() {
        }

        static PlatformCameraDescription fromList(ArrayList<Object> arrayList) {
            PlatformCameraDescription platformCameraDescription = new PlatformCameraDescription();
            platformCameraDescription.setName((String) arrayList.get(0));
            platformCameraDescription.setLensDirection((PlatformCameraLensDirection) arrayList.get(1));
            platformCameraDescription.setSensorOrientation((Long) arrayList.get(2));
            return platformCameraDescription;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && PlatformCameraDescription.class == obj.getClass()) {
                PlatformCameraDescription platformCameraDescription = (PlatformCameraDescription) obj;
                if (this.name.equals(platformCameraDescription.name) && this.lensDirection.equals(platformCameraDescription.lensDirection) && this.sensorOrientation.equals(platformCameraDescription.sensorOrientation)) {
                    return true;
                }
            }
            return false;
        }

        public PlatformCameraLensDirection getLensDirection() {
            return this.lensDirection;
        }

        public String getName() {
            return this.name;
        }

        public Long getSensorOrientation() {
            return this.sensorOrientation;
        }

        public int hashCode() {
            return Objects.hash(this.name, this.lensDirection, this.sensorOrientation);
        }

        public void setLensDirection(PlatformCameraLensDirection platformCameraLensDirection) {
            if (platformCameraLensDirection == null) {
                throw new IllegalStateException("Nonnull field \"lensDirection\" is null.");
            }
            this.lensDirection = platformCameraLensDirection;
        }

        public void setName(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            }
            this.name = str;
        }

        public void setSensorOrientation(Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"sensorOrientation\" is null.");
            }
            this.sensorOrientation = l;
        }

        ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.name);
            arrayList.add(this.lensDirection);
            arrayList.add(this.sensorOrientation);
            return arrayList;
        }
    }

    public enum PlatformCameraLensDirection {
        FRONT(0),
        BACK(1),
        EXTERNAL(2);

        final int index;

        PlatformCameraLensDirection(int i) {
            this.index = i;
        }
    }

    public static final class PlatformCameraState {
        private PlatformExposureMode exposureMode;
        private Boolean exposurePointSupported;
        private PlatformFocusMode focusMode;
        private Boolean focusPointSupported;
        private PlatformSize previewSize;

        public static final class Builder {
            private PlatformExposureMode exposureMode;
            private Boolean exposurePointSupported;
            private PlatformFocusMode focusMode;
            private Boolean focusPointSupported;
            private PlatformSize previewSize;

            public PlatformCameraState build() {
                PlatformCameraState platformCameraState = new PlatformCameraState();
                platformCameraState.setPreviewSize(this.previewSize);
                platformCameraState.setExposureMode(this.exposureMode);
                platformCameraState.setFocusMode(this.focusMode);
                platformCameraState.setExposurePointSupported(this.exposurePointSupported);
                platformCameraState.setFocusPointSupported(this.focusPointSupported);
                return platformCameraState;
            }

            @CanIgnoreReturnValue
            public Builder setExposureMode(PlatformExposureMode platformExposureMode) {
                this.exposureMode = platformExposureMode;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setExposurePointSupported(Boolean bool) {
                this.exposurePointSupported = bool;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setFocusMode(PlatformFocusMode platformFocusMode) {
                this.focusMode = platformFocusMode;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setFocusPointSupported(Boolean bool) {
                this.focusPointSupported = bool;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setPreviewSize(PlatformSize platformSize) {
                this.previewSize = platformSize;
                return this;
            }
        }

        PlatformCameraState() {
        }

        static PlatformCameraState fromList(ArrayList<Object> arrayList) {
            PlatformCameraState platformCameraState = new PlatformCameraState();
            platformCameraState.setPreviewSize((PlatformSize) arrayList.get(0));
            platformCameraState.setExposureMode((PlatformExposureMode) arrayList.get(1));
            platformCameraState.setFocusMode((PlatformFocusMode) arrayList.get(2));
            platformCameraState.setExposurePointSupported((Boolean) arrayList.get(3));
            platformCameraState.setFocusPointSupported((Boolean) arrayList.get(4));
            return platformCameraState;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && PlatformCameraState.class == obj.getClass()) {
                PlatformCameraState platformCameraState = (PlatformCameraState) obj;
                if (this.previewSize.equals(platformCameraState.previewSize) && this.exposureMode.equals(platformCameraState.exposureMode) && this.focusMode.equals(platformCameraState.focusMode) && this.exposurePointSupported.equals(platformCameraState.exposurePointSupported) && this.focusPointSupported.equals(platformCameraState.focusPointSupported)) {
                    return true;
                }
            }
            return false;
        }

        public PlatformExposureMode getExposureMode() {
            return this.exposureMode;
        }

        public Boolean getExposurePointSupported() {
            return this.exposurePointSupported;
        }

        public PlatformFocusMode getFocusMode() {
            return this.focusMode;
        }

        public Boolean getFocusPointSupported() {
            return this.focusPointSupported;
        }

        public PlatformSize getPreviewSize() {
            return this.previewSize;
        }

        public int hashCode() {
            return Objects.hash(this.previewSize, this.exposureMode, this.focusMode, this.exposurePointSupported, this.focusPointSupported);
        }

        public void setExposureMode(PlatformExposureMode platformExposureMode) {
            if (platformExposureMode == null) {
                throw new IllegalStateException("Nonnull field \"exposureMode\" is null.");
            }
            this.exposureMode = platformExposureMode;
        }

        public void setExposurePointSupported(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"exposurePointSupported\" is null.");
            }
            this.exposurePointSupported = bool;
        }

        public void setFocusMode(PlatformFocusMode platformFocusMode) {
            if (platformFocusMode == null) {
                throw new IllegalStateException("Nonnull field \"focusMode\" is null.");
            }
            this.focusMode = platformFocusMode;
        }

        public void setFocusPointSupported(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"focusPointSupported\" is null.");
            }
            this.focusPointSupported = bool;
        }

        public void setPreviewSize(PlatformSize platformSize) {
            if (platformSize == null) {
                throw new IllegalStateException("Nonnull field \"previewSize\" is null.");
            }
            this.previewSize = platformSize;
        }

        ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.previewSize);
            arrayList.add(this.exposureMode);
            arrayList.add(this.focusMode);
            arrayList.add(this.exposurePointSupported);
            arrayList.add(this.focusPointSupported);
            return arrayList;
        }
    }

    public enum PlatformDeviceOrientation {
        PORTRAIT_UP(0),
        PORTRAIT_DOWN(1),
        LANDSCAPE_LEFT(2),
        LANDSCAPE_RIGHT(3);

        final int index;

        PlatformDeviceOrientation(int i) {
            this.index = i;
        }
    }

    public enum PlatformExposureMode {
        AUTO(0),
        LOCKED(1);

        final int index;

        PlatformExposureMode(int i) {
            this.index = i;
        }
    }

    public enum PlatformFlashMode {
        OFF(0),
        AUTO(1),
        ALWAYS(2),
        TORCH(3);

        final int index;

        PlatformFlashMode(int i) {
            this.index = i;
        }
    }

    public enum PlatformFocusMode {
        AUTO(0),
        LOCKED(1);

        final int index;

        PlatformFocusMode(int i) {
            this.index = i;
        }
    }

    public enum PlatformImageFormatGroup {
        YUV420(0),
        JPEG(1),
        NV21(2);

        final int index;

        PlatformImageFormatGroup(int i) {
            this.index = i;
        }
    }

    public static final class PlatformMediaSettings {
        private Long audioBitrate;
        private Boolean enableAudio;
        private Long fps;
        private PlatformResolutionPreset resolutionPreset;
        private Long videoBitrate;

        public static final class Builder {
            private Long audioBitrate;
            private Boolean enableAudio;
            private Long fps;
            private PlatformResolutionPreset resolutionPreset;
            private Long videoBitrate;

            public PlatformMediaSettings build() {
                PlatformMediaSettings platformMediaSettings = new PlatformMediaSettings();
                platformMediaSettings.setResolutionPreset(this.resolutionPreset);
                platformMediaSettings.setFps(this.fps);
                platformMediaSettings.setVideoBitrate(this.videoBitrate);
                platformMediaSettings.setAudioBitrate(this.audioBitrate);
                platformMediaSettings.setEnableAudio(this.enableAudio);
                return platformMediaSettings;
            }

            @CanIgnoreReturnValue
            public Builder setAudioBitrate(Long l) {
                this.audioBitrate = l;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setEnableAudio(Boolean bool) {
                this.enableAudio = bool;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setFps(Long l) {
                this.fps = l;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setResolutionPreset(PlatformResolutionPreset platformResolutionPreset) {
                this.resolutionPreset = platformResolutionPreset;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setVideoBitrate(Long l) {
                this.videoBitrate = l;
                return this;
            }
        }

        PlatformMediaSettings() {
        }

        static PlatformMediaSettings fromList(ArrayList<Object> arrayList) {
            PlatformMediaSettings platformMediaSettings = new PlatformMediaSettings();
            platformMediaSettings.setResolutionPreset((PlatformResolutionPreset) arrayList.get(0));
            platformMediaSettings.setFps((Long) arrayList.get(1));
            platformMediaSettings.setVideoBitrate((Long) arrayList.get(2));
            platformMediaSettings.setAudioBitrate((Long) arrayList.get(3));
            platformMediaSettings.setEnableAudio((Boolean) arrayList.get(4));
            return platformMediaSettings;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && PlatformMediaSettings.class == obj.getClass()) {
                PlatformMediaSettings platformMediaSettings = (PlatformMediaSettings) obj;
                if (this.resolutionPreset.equals(platformMediaSettings.resolutionPreset) && Objects.equals(this.fps, platformMediaSettings.fps) && Objects.equals(this.videoBitrate, platformMediaSettings.videoBitrate) && Objects.equals(this.audioBitrate, platformMediaSettings.audioBitrate) && this.enableAudio.equals(platformMediaSettings.enableAudio)) {
                    return true;
                }
            }
            return false;
        }

        public Long getAudioBitrate() {
            return this.audioBitrate;
        }

        public Boolean getEnableAudio() {
            return this.enableAudio;
        }

        public Long getFps() {
            return this.fps;
        }

        public PlatformResolutionPreset getResolutionPreset() {
            return this.resolutionPreset;
        }

        public Long getVideoBitrate() {
            return this.videoBitrate;
        }

        public int hashCode() {
            return Objects.hash(this.resolutionPreset, this.fps, this.videoBitrate, this.audioBitrate, this.enableAudio);
        }

        public void setAudioBitrate(Long l) {
            this.audioBitrate = l;
        }

        public void setEnableAudio(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"enableAudio\" is null.");
            }
            this.enableAudio = bool;
        }

        public void setFps(Long l) {
            this.fps = l;
        }

        public void setResolutionPreset(PlatformResolutionPreset platformResolutionPreset) {
            if (platformResolutionPreset == null) {
                throw new IllegalStateException("Nonnull field \"resolutionPreset\" is null.");
            }
            this.resolutionPreset = platformResolutionPreset;
        }

        public void setVideoBitrate(Long l) {
            this.videoBitrate = l;
        }

        ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.resolutionPreset);
            arrayList.add(this.fps);
            arrayList.add(this.videoBitrate);
            arrayList.add(this.audioBitrate);
            arrayList.add(this.enableAudio);
            return arrayList;
        }
    }

    public static final class PlatformPoint {
        private Double x;
        private Double y;

        public static final class Builder {
            private Double x;
            private Double y;

            public PlatformPoint build() {
                PlatformPoint platformPoint = new PlatformPoint();
                platformPoint.setX(this.x);
                platformPoint.setY(this.y);
                return platformPoint;
            }

            @CanIgnoreReturnValue
            public Builder setX(Double d) {
                this.x = d;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setY(Double d) {
                this.y = d;
                return this;
            }
        }

        PlatformPoint() {
        }

        static PlatformPoint fromList(ArrayList<Object> arrayList) {
            PlatformPoint platformPoint = new PlatformPoint();
            platformPoint.setX((Double) arrayList.get(0));
            platformPoint.setY((Double) arrayList.get(1));
            return platformPoint;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && PlatformPoint.class == obj.getClass()) {
                PlatformPoint platformPoint = (PlatformPoint) obj;
                if (this.x.equals(platformPoint.x) && this.y.equals(platformPoint.y)) {
                    return true;
                }
            }
            return false;
        }

        public Double getX() {
            return this.x;
        }

        public Double getY() {
            return this.y;
        }

        public int hashCode() {
            return Objects.hash(this.x, this.y);
        }

        public void setX(Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"x\" is null.");
            }
            this.x = d;
        }

        public void setY(Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"y\" is null.");
            }
            this.y = d;
        }

        ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.x);
            arrayList.add(this.y);
            return arrayList;
        }
    }

    public enum PlatformResolutionPreset {
        LOW(0),
        MEDIUM(1),
        HIGH(2),
        VERY_HIGH(3),
        ULTRA_HIGH(4),
        MAX(5);

        final int index;

        PlatformResolutionPreset(int i) {
            this.index = i;
        }
    }

    public static final class PlatformSize {
        private Double height;
        private Double width;

        public static final class Builder {
            private Double height;
            private Double width;

            public PlatformSize build() {
                PlatformSize platformSize = new PlatformSize();
                platformSize.setWidth(this.width);
                platformSize.setHeight(this.height);
                return platformSize;
            }

            @CanIgnoreReturnValue
            public Builder setHeight(Double d) {
                this.height = d;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setWidth(Double d) {
                this.width = d;
                return this;
            }
        }

        PlatformSize() {
        }

        static PlatformSize fromList(ArrayList<Object> arrayList) {
            PlatformSize platformSize = new PlatformSize();
            platformSize.setWidth((Double) arrayList.get(0));
            platformSize.setHeight((Double) arrayList.get(1));
            return platformSize;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && PlatformSize.class == obj.getClass()) {
                PlatformSize platformSize = (PlatformSize) obj;
                if (this.width.equals(platformSize.width) && this.height.equals(platformSize.height)) {
                    return true;
                }
            }
            return false;
        }

        public Double getHeight() {
            return this.height;
        }

        public Double getWidth() {
            return this.width;
        }

        public int hashCode() {
            return Objects.hash(this.width, this.height);
        }

        public void setHeight(Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"height\" is null.");
            }
            this.height = d;
        }

        public void setWidth(Double d) {
            if (d == null) {
                throw new IllegalStateException("Nonnull field \"width\" is null.");
            }
            this.width = d;
        }

        ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.width);
            arrayList.add(this.height);
            return arrayList;
        }
    }

    public interface Result<T> {
        void error(Throwable th);

        void success(T t);
    }

    public interface VoidResult {
        void error(Throwable th);

        void success();
    }

    protected static FlutterError createConnectionError(String str) {
        return new FlutterError("channel-error", "Unable to establish connection on channel: " + str + ".", Utils.Str.EMPTY_STRING);
    }

    protected static ArrayList<Object> wrapError(Throwable th) {
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            arrayList.add(flutterError.code);
            arrayList.add(flutterError.getMessage());
            arrayList.add(flutterError.details);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }
}
