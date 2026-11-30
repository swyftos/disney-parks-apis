package com.disney.wdpro.mstemplate.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\ba\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001:\trstuvwxyzB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050iH\u0007J\u001c\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050l0k2\b\u0010m\u001a\u0004\u0018\u00010\u0005J\u001c\u0010n\u001a\u00020o2\u0012\u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050l0kH\u0002J\u0012\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050l0kJ\u001c\u0010q\u001a\u00020o2\u0012\u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050l0kH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020gX\u0086T¢\u0006\u0002\n\u0000¨\u0006{"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants;", "", "<init>", "()V", "BACKGROUND_DEFAULT_COLOR", "", "MOSAICNAME", "BLURNAME", "FX_TRANSFORM_2D", "FX_TRANSFORM_2D_ROTATION", "FX_TRANSFORM_2D_SCALE_X", "FX_TRANSFORM_2D_SCALE_Y", "FX_TRANSFORM_2D_TRANS_X", "FX_TRANSFORM_2D_TRANS_Y", "FX_VIGNETTE", "FX_SHARPEN", "ADJUST_TYPE_BASIC_IMAGE_ADJUST", "ADJUST_BRIGHTNESS", "ADJUST_CONTRAST", "ADJUST_SATURATION", "ADJUST_HIGHTLIGHT", "ADJUST_SHADOW", "ADJUST_BLACKPOINT", "ADJUST_TINT", "ADJUST_TEMPERATURE", "ADJUST_AMOUNT", "ADJUST_DEGREE", "KEY_VIDEO_MODE", "PROPERTY_FX", "KEY_BACKGROUND_MODE", "VALUE_COLOR_BACKGROUND_MODE", "VALUE_BLUR_BACKGROUND_MODE", "VALUE_IMAGE_BACKGROUND_MODE", "KEY_BACKGROUND_COLOR", "KEY_BACKGROUND_BLUR_RADIUS", "KEY_BACKGROUND_IMAGE_PATH", "KEY_BACKGROUND_ROTATION", "PROPERTY_OPACITY", "PACKAGE_ID", "PACKAGE2_ID", "POST_PACKAGE_ID", "POST_PACKAGE2_ID", "IS_POST_STORY_BOARD_3D", "PACKAGE_EFFECT_IN", "PACKAGE_EFFECT_OUT", "PACKAGE2_EFFECT_IN", "PACKAGE2_EFFECT_OUT", "PACKAGE_TYPE_ANIMATION_IN", "AMPLITUDE", "SCAN_VALUE", "PAN_VALUE", "KEY_MASK_GENERATOR", "KEY_MASK_KEEP_RGB", "KEY_MASK_INVERSE_REGION", "KEY_MASK_REGION_INFO", "KEY_MASK_FEATHER_WIDTH", "KEY_MASK_COORDINATE_SYSTEM", "KEY_CROPPER_TRANS_X", "KEY_CROPPER_TRANS_Y", "KEY_CROPPER_SCALE_X", "KEY_CROPPER_SCALE_Y", "KEY_CROPPER_ROTATION", "KEY_CROPPER_ASSET_ASPECT_RATIO", "KEY_CROPPER_REGION_INFO", "KEY_CROPPER_IS_NORMALIZED_COORD", "KEY_CROPPER_FORCE_IDENTICAL_POSITION", "KEY_PROPERTY_MASK_REGION_INFO", "KEY_PROPERTY_MASK_INVERSE_REGION", "KEY_PROPERTY_MASK_FEATHER_WIDTH", "FX_POSITIONER", "KEY_UNIT_RADIUS", "KEY_REGION", "KEY_ATTACHMENT_RESET_PLAY_POINT", "KEY_ATTACHMENT_LOOP_PLAY_POINT_START", "KEY_ATTACHMENT_LOOP_PLAY_POINT_END", "SEGMENTATION", "INVERSE_SEGMENT", "OUTPUT_MASK", "SET_ALPHA", "ALPHA_FILE", "ALPHA_CLIP_TRIM_USED", "TYPE_BUILD_IN", "TYPE_PACKAGE", "TYPE_RAW_PACKAGE", "TYPE_RAW_BUILTIN", "TYPE_PROPERTY", "VIDEO_FX_AR_SCENE", "VIDEO_FX_PRAM_SCENE_ID", "VIDEO_FX_BEAUTY_EFFECT", "VIDEO_FX_BEAUTY_FAST_MODE", "VIDEO_FX_BEAUTY_FAST_FACE_DETECTION", "VIDEO_FX_BEAUTY_SHAPE", "FACE_MESH_INTERNAL_ENABLED", "VIDEO_FX_SINGLE_BUFFER_MODE", "VIDEO_FX_FACE_SIZE_WARP_DEGREE", "VIDEO_FX_EYE_SIZE_WARP_DEGREE", "VIDEO_FX_CHIN_LENGTH_WARP_DEGREE", "VIDEO_FX_FOREHEAD_HEIGHT_WARP_DEGREE", "VIDEO_FX_NOSE_WIDTH_WARP_DEGREE", "VIDEO_FX_MOUTH_SIZE_WARP_DEGREE", "AUDIO_FX_CHANGE_SPEED", "TEMPLATE_KEY_FOOTAGE_FX_GROUP", "sHdrBitDepth", "", "getKeyToAdjustFxMap", "", "getFxParams", "", "", "fxName", "getBeautyParam", "", "data", "getShapeParam", "AspectRatio", "MasterKeyer", "Mosic", NvsConstants.VALUE_BLUR_BACKGROUND_MODE, "TransForm2D", "Beauty", "BeautyShapeID", "BeautyShapeDegree", "Crop", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NvsConstants {
    public static final String ADJUST_AMOUNT = "Amount";
    public static final String ADJUST_BLACKPOINT = "Blackpoint";
    public static final String ADJUST_BRIGHTNESS = "Brightness";
    public static final String ADJUST_CONTRAST = "Contrast";
    public static final String ADJUST_DEGREE = "Degree";
    public static final String ADJUST_HIGHTLIGHT = "Highlight";
    public static final String ADJUST_SATURATION = "Saturation";
    public static final String ADJUST_SHADOW = "Shadow";
    public static final String ADJUST_TEMPERATURE = "Temperature";
    public static final String ADJUST_TINT = "Tint";
    public static final String ADJUST_TYPE_BASIC_IMAGE_ADJUST = "BasicImageAdjust";
    public static final String ALPHA_CLIP_TRIM_USED = "Clip Trim Used";
    public static final String ALPHA_FILE = "Alpha File";
    public static final String AMPLITUDE = "amplitude";
    public static final String AUDIO_FX_CHANGE_SPEED = "Change Speed";
    public static final String BACKGROUND_DEFAULT_COLOR = "#000000";
    public static final String BLURNAME = "Gaussian Blur";
    public static final String FACE_MESH_INTERNAL_ENABLED = "Face Mesh Internal Enabled";
    public static final String FX_POSITIONER = "Positioner";
    public static final String FX_SHARPEN = "Sharpen";
    public static final String FX_TRANSFORM_2D = "Transform 2D";
    public static final String FX_TRANSFORM_2D_ROTATION = "Rotation";
    public static final String FX_TRANSFORM_2D_SCALE_X = "Scale X";
    public static final String FX_TRANSFORM_2D_SCALE_Y = "Scale Y";
    public static final String FX_TRANSFORM_2D_TRANS_X = "Trans X";
    public static final String FX_TRANSFORM_2D_TRANS_Y = "Trans Y";
    public static final String FX_VIGNETTE = "Vignette";
    public static final NvsConstants INSTANCE = new NvsConstants();
    public static final String INVERSE_SEGMENT = "Inverse Segment";
    public static final String IS_POST_STORY_BOARD_3D = "Is Post Storyboard 3D";
    public static final String KEY_ATTACHMENT_LOOP_PLAY_POINT_END = "loop_play_point_end";
    public static final String KEY_ATTACHMENT_LOOP_PLAY_POINT_START = "loop_play_point_start";
    public static final String KEY_ATTACHMENT_RESET_PLAY_POINT = "reset_play_point";
    public static final String KEY_BACKGROUND_BLUR_RADIUS = "Background Blur Radius";
    public static final String KEY_BACKGROUND_COLOR = "Background Color";
    public static final String KEY_BACKGROUND_IMAGE_PATH = "Background Image";
    public static final String KEY_BACKGROUND_MODE = "Background Mode";
    public static final String KEY_BACKGROUND_ROTATION = "Enable Background Rotation";
    public static final String KEY_CROPPER_ASSET_ASPECT_RATIO = "cropperAssetAspectRatio";
    public static final String KEY_CROPPER_FORCE_IDENTICAL_POSITION = "Force Identical Position";
    public static final String KEY_CROPPER_IS_NORMALIZED_COORD = "Is Normalized Coord";
    public static final String KEY_CROPPER_REGION_INFO = "Region Info";
    public static final String KEY_CROPPER_ROTATION = "Rotation";
    public static final String KEY_CROPPER_SCALE_X = "Scale X";
    public static final String KEY_CROPPER_SCALE_Y = "Scale Y";
    public static final String KEY_CROPPER_TRANS_X = "Trans X";
    public static final String KEY_CROPPER_TRANS_Y = "Trans Y";
    public static final String KEY_MASK_COORDINATE_SYSTEM = "Coordinate System";
    public static final String KEY_MASK_FEATHER_WIDTH = "Feather Width";
    public static final String KEY_MASK_GENERATOR = "Mask Generator";
    public static final String KEY_MASK_INVERSE_REGION = "Inverse Region";
    public static final String KEY_MASK_KEEP_RGB = "Keep RGB";
    public static final String KEY_MASK_REGION_INFO = "Region Info";
    public static final String KEY_PROPERTY_MASK_FEATHER_WIDTH = "Mask Feather Width";
    public static final String KEY_PROPERTY_MASK_INVERSE_REGION = "Mask Inverse Region";
    public static final String KEY_PROPERTY_MASK_REGION_INFO = "Mask Region Info";
    public static final String KEY_REGION = "region";
    public static final String KEY_UNIT_RADIUS = "Radius";
    public static final String KEY_VIDEO_MODE = "Video Mode";
    public static final String MOSAICNAME = "Mosaic";
    public static final String OUTPUT_MASK = "Output Mask";
    public static final String PACKAGE2_EFFECT_IN = "Package2 Effect In";
    public static final String PACKAGE2_EFFECT_OUT = "Package2 Effect Out";
    public static final String PACKAGE2_ID = "Package2 Id";
    public static final String PACKAGE_EFFECT_IN = "Package Effect In";
    public static final String PACKAGE_EFFECT_OUT = "Package Effect Out";
    public static final String PACKAGE_ID = "Package Id";
    public static final String PACKAGE_TYPE_ANIMATION_IN = "animation in";
    public static final String PAN_VALUE = "Pan Value";
    public static final String POST_PACKAGE2_ID = "Post Package2 Id";
    public static final String POST_PACKAGE_ID = "Post Package Id";
    public static final String PROPERTY_FX = "Positioner";
    public static final String PROPERTY_OPACITY = "Opacity";
    public static final String SCAN_VALUE = "Scan Value";
    public static final String SEGMENTATION = "Segmentation";
    public static final String SET_ALPHA = "Set Alpha";
    public static final String TEMPLATE_KEY_FOOTAGE_FX_GROUP = "MSTemplate-FxGroup";
    public static final String TYPE_BUILD_IN = "builtin";
    public static final String TYPE_PACKAGE = "package";
    public static final String TYPE_PROPERTY = "Positioner";
    public static final String TYPE_RAW_BUILTIN = "rawBuiltin";
    public static final String TYPE_RAW_PACKAGE = "rawPackage";
    public static final String VALUE_BLUR_BACKGROUND_MODE = "Blur";
    public static final String VALUE_COLOR_BACKGROUND_MODE = "Color Solid";
    public static final String VALUE_IMAGE_BACKGROUND_MODE = "Image File";
    public static final String VIDEO_FX_AR_SCENE = "AR Scene";
    public static final String VIDEO_FX_BEAUTY_EFFECT = "Beauty Effect";
    public static final String VIDEO_FX_BEAUTY_FAST_FACE_DETECTION = "Fast Face Detection";
    public static final String VIDEO_FX_BEAUTY_FAST_MODE = "Beauty Fast Mode Enabled";
    public static final String VIDEO_FX_BEAUTY_SHAPE = "Beauty Shape";
    public static final String VIDEO_FX_CHIN_LENGTH_WARP_DEGREE = "Chin Length Warp Degree";
    public static final String VIDEO_FX_EYE_SIZE_WARP_DEGREE = "Eye Size Warp Degree";
    public static final String VIDEO_FX_FACE_SIZE_WARP_DEGREE = "Face Size Warp Degree";
    public static final String VIDEO_FX_FOREHEAD_HEIGHT_WARP_DEGREE = "Forehead Height Warp Degree";
    public static final String VIDEO_FX_MOUTH_SIZE_WARP_DEGREE = "Mouth Size Warp Degree";
    public static final String VIDEO_FX_NOSE_WIDTH_WARP_DEGREE = "Nose Width Warp Degree";
    public static final String VIDEO_FX_PRAM_SCENE_ID = "Scene Id";
    public static final String VIDEO_FX_SINGLE_BUFFER_MODE = "Single Buffer Mode";
    public static final int sHdrBitDepth = -1;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$AspectRatio;", "", "<init>", "()V", "", "AspectRatio_All", "I", "getAspectRatio_All", "()I", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AspectRatio {
        public static final AspectRatio INSTANCE = new AspectRatio();
        private static final int AspectRatio_All = 7807;

        private AspectRatio() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$Beauty;", "", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Beauty {
        public static final Beauty INSTANCE = new Beauty();

        private Beauty() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$BeautyShapeDegree;", "", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BeautyShapeDegree {
        public static final BeautyShapeDegree INSTANCE = new BeautyShapeDegree();

        private BeautyShapeDegree() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$BeautyShapeID;", "", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BeautyShapeID {
        public static final BeautyShapeID INSTANCE = new BeautyShapeID();

        private BeautyShapeID() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$Blur;", "", "<init>", "()V", "", "RADIUS", "Ljava/lang/String;", "getRADIUS", "()Ljava/lang/String;", "REGION", "getREGION", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Blur {
        public static final Blur INSTANCE = new Blur();
        private static final String RADIUS = NvsConstants.KEY_UNIT_RADIUS;
        private static final String REGION = "region";

        private Blur() {
        }

        public final String getRADIUS() {
            return RADIUS;
        }

        public final String getREGION() {
            return REGION;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$Crop;", "", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Crop {
        public static final Crop INSTANCE = new Crop();

        private Crop() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$MasterKeyer;", "", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MasterKeyer {
        public static final MasterKeyer INSTANCE = new MasterKeyer();

        private MasterKeyer() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$Mosic;", "", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Mosic {
        public static final Mosic INSTANCE = new Mosic();

        private Mosic() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/NvsConstants$TransForm2D;", "", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TransForm2D {
        public static final TransForm2D INSTANCE = new TransForm2D();

        private TransForm2D() {
        }
    }

    private NvsConstants() {
    }

    private final void getBeautyParam(List<String[]> data) {
        data.add(new String[]{"boolean", VIDEO_FX_BEAUTY_EFFECT});
        data.add(new String[]{"float", "Beauty Strength"});
        data.add(new String[]{"float", "Beauty Whitening"});
        data.add(new String[]{"float", "Beauty Reddening"});
    }

    private final void getShapeParam(List<String[]> data) {
        data.add(new String[]{"boolean", VIDEO_FX_BEAUTY_SHAPE});
        data.add(new String[]{"float", VIDEO_FX_FACE_SIZE_WARP_DEGREE});
        data.add(new String[]{"float", VIDEO_FX_EYE_SIZE_WARP_DEGREE});
        data.add(new String[]{"float", VIDEO_FX_CHIN_LENGTH_WARP_DEGREE});
        data.add(new String[]{"float", VIDEO_FX_FOREHEAD_HEIGHT_WARP_DEGREE});
        data.add(new String[]{"float", VIDEO_FX_NOSE_WIDTH_WARP_DEGREE});
        data.add(new String[]{"float", VIDEO_FX_MOUTH_SIZE_WARP_DEGREE});
        data.add(new String[]{"string", "Face Mesh Chin Length Custom Package Id"});
        data.add(new String[]{"string", "Face Mesh Face Size Custom Package Id"});
        data.add(new String[]{"string", "Face Mesh Eye Size Custom Package Id"});
        data.add(new String[]{"string", "Face Mesh Nose Width Custom Package Id"});
        data.add(new String[]{"string", "Face Mesh Face Length Custom Package Id"});
        data.add(new String[]{"string", "Warp Forehead Height Custom Package Id"});
        data.add(new String[]{"string", "Face Mesh Mouth Size Custom Package Id"});
        data.add(new String[]{"float", "Face Mesh Chin Length Degree"});
        data.add(new String[]{"float", "Face Mesh Face Size Degree"});
        data.add(new String[]{"float", "Face Mesh Eye Size Degree"});
        data.add(new String[]{"float", "Face Mesh Nose Width Degree"});
        data.add(new String[]{"float", "Face Mesh Face Length Degree"});
        data.add(new String[]{"float", VIDEO_FX_FOREHEAD_HEIGHT_WARP_DEGREE});
        data.add(new String[]{"float", "Face Mesh Mouth Size Degree"});
    }

    public final List<String[]> getBeautyParam() {
        ArrayList arrayList = new ArrayList();
        getBeautyParam(arrayList);
        return arrayList;
    }

    public final List<String[]> getFxParams(String fxName) {
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual("Positioner", fxName)) {
            arrayList.add(new String[]{"string", KEY_BACKGROUND_MODE});
            arrayList.add(new String[]{"float", "Rotation"});
            arrayList.add(new String[]{"float", "Scale X"});
            arrayList.add(new String[]{"float", "Scale Y"});
            arrayList.add(new String[]{"float", "Trans X"});
            arrayList.add(new String[]{"float", "Trans Y"});
            arrayList.add(new String[]{"float", PROPERTY_OPACITY});
            arrayList.add(new String[]{"string", KEY_BACKGROUND_COLOR});
            arrayList.add(new String[]{"string", KEY_BACKGROUND_IMAGE_PATH});
            arrayList.add(new String[]{"float", KEY_BACKGROUND_BLUR_RADIUS});
            arrayList.add(new String[]{"boolean", KEY_BACKGROUND_ROTATION});
            arrayList.add(new String[]{"string", PACKAGE_ID});
            arrayList.add(new String[]{"string", PACKAGE2_ID});
            arrayList.add(new String[]{"string", POST_PACKAGE_ID});
            arrayList.add(new String[]{"string", POST_PACKAGE2_ID});
            arrayList.add(new String[]{"float", PACKAGE_EFFECT_IN});
            arrayList.add(new String[]{"float", PACKAGE_EFFECT_OUT});
            arrayList.add(new String[]{"float", PACKAGE2_EFFECT_IN});
            arrayList.add(new String[]{"float", PACKAGE2_EFFECT_OUT});
            arrayList.add(new String[]{"boolean", PACKAGE_TYPE_ANIMATION_IN});
            arrayList.add(new String[]{"string", AMPLITUDE});
            arrayList.add(new String[]{"float", SCAN_VALUE});
            arrayList.add(new String[]{"float", PAN_VALUE});
            arrayList.add(new String[]{"Object", KEY_PROPERTY_MASK_REGION_INFO});
            arrayList.add(new String[]{"boolean", KEY_PROPERTY_MASK_INVERSE_REGION});
            arrayList.add(new String[]{"float", KEY_PROPERTY_MASK_FEATHER_WIDTH});
            return arrayList;
        }
        if (Intrinsics.areEqual(VIDEO_FX_AR_SCENE, fxName)) {
            arrayList.add(new String[]{"string", VIDEO_FX_PRAM_SCENE_ID});
            getBeautyParam(arrayList);
            getShapeParam(arrayList);
            return arrayList;
        }
        if (Intrinsics.areEqual(KEY_MASK_GENERATOR, fxName)) {
            arrayList.add(new String[]{"Object", "Region Info"});
            arrayList.add(new String[]{"boolean", KEY_MASK_INVERSE_REGION});
            arrayList.add(new String[]{"float", KEY_MASK_FEATHER_WIDTH});
            arrayList.add(new String[]{"boolean", KEY_MASK_KEEP_RGB});
            arrayList.add(new String[]{"boolean", KEY_MASK_COORDINATE_SYSTEM});
            return arrayList;
        }
        if (Intrinsics.areEqual(ADJUST_TYPE_BASIC_IMAGE_ADJUST, fxName)) {
            arrayList.add(new String[]{"float", ADJUST_BLACKPOINT});
            arrayList.add(new String[]{"float", ADJUST_SHADOW});
            arrayList.add(new String[]{"float", ADJUST_HIGHTLIGHT});
            arrayList.add(new String[]{"float", ADJUST_SATURATION});
            arrayList.add(new String[]{"float", ADJUST_CONTRAST});
            arrayList.add(new String[]{"float", ADJUST_BRIGHTNESS});
            return arrayList;
        }
        if (Intrinsics.areEqual(FX_SHARPEN, fxName)) {
            arrayList.add(new String[]{"float", ADJUST_AMOUNT});
            return arrayList;
        }
        if (Intrinsics.areEqual(FX_VIGNETTE, fxName)) {
            arrayList.add(new String[]{"float", ADJUST_DEGREE});
            return arrayList;
        }
        if (Intrinsics.areEqual(ADJUST_TINT, fxName)) {
            arrayList.add(new String[]{"float", ADJUST_TEMPERATURE});
            arrayList.add(new String[]{"float", ADJUST_TINT});
            return arrayList;
        }
        if (Intrinsics.areEqual(SET_ALPHA, fxName)) {
            arrayList.add(new String[]{"string", ALPHA_FILE});
            arrayList.add(new String[]{"boolean", ALPHA_CLIP_TRIM_USED});
            return arrayList;
        }
        if (Intrinsics.areEqual("Master Keyer", fxName)) {
            arrayList.add(new String[]{"boolean", "Ignore Region Background"});
            arrayList.add(new String[]{"boolean", "Reverse Region"});
            arrayList.add(new String[]{"float", "Filter Intensity"});
            arrayList.add(new String[]{"float", "RGB Softness"});
            arrayList.add(new String[]{"float", "Val Roll Off"});
            arrayList.add(new String[]{"float", "Sat Roll Off"});
            arrayList.add(new String[]{"float", "Region Feather Width"});
            arrayList.add(new String[]{"float", "Sat Width"});
            arrayList.add(new String[]{"float", "Val Width"});
            arrayList.add(new String[]{"float", "Spill Removal Intensity"});
            arrayList.add(new String[]{"float", "Aperture"});
            arrayList.add(new String[]{"Object", "Keyer Mode"});
            arrayList.add(new String[]{"float", "Shrink Intensity"});
            arrayList.add(new String[]{"boolean", "Disable Premultiply"});
            arrayList.add(new String[]{"boolean", "Enable Region"});
            arrayList.add(new String[]{"float", "Softeness Amendment"});
            arrayList.add(new String[]{"boolean", "Spill Removal"});
            arrayList.add(new String[]{"float", "Hue Roll Off"});
            arrayList.add(new String[]{"Object", "Key Color"});
            return arrayList;
        }
        if (Intrinsics.areEqual(MOSAICNAME, fxName)) {
            arrayList.add(new String[]{"string", "Region Storyboard Resource Dir Path"});
            arrayList.add(new String[]{"string", "Region Storyboard Description String"});
            arrayList.add(new String[]{"float", "Region Feather Width"});
            arrayList.add(new String[]{"float", "Filter Intensity"});
            arrayList.add(new String[]{"boolean", "Reverse Region"});
            arrayList.add(new String[]{"boolean", "Align Center"});
            arrayList.add(new String[]{"boolean", "Enable Region"});
            arrayList.add(new String[]{"boolean", "Ignore Region Background"});
            arrayList.add(new String[]{"float", "Unit Size"});
            arrayList.add(new String[]{"Object", "region"});
            return arrayList;
        }
        if (Intrinsics.areEqual(BLURNAME, fxName)) {
            arrayList.add(new String[]{"string", "Region Storyboard Resource Dir Path"});
            arrayList.add(new String[]{"string", "Region Storyboard Description String"});
            arrayList.add(new String[]{"float", "Region Feather Width"});
            arrayList.add(new String[]{"float", "Filter Intensity"});
            arrayList.add(new String[]{"boolean", "Enable Region"});
            arrayList.add(new String[]{"boolean", "Ignore Region Background"});
            Blur blur = Blur.INSTANCE;
            arrayList.add(new String[]{"float", blur.getRADIUS()});
            arrayList.add(new String[]{"Object", blur.getREGION()});
            return arrayList;
        }
        if (Intrinsics.areEqual(FX_TRANSFORM_2D, fxName)) {
            arrayList.add(new String[]{"float", "Anchor X"});
            arrayList.add(new String[]{"float", "Anchor Y"});
            arrayList.add(new String[]{"float", "Scale X"});
            arrayList.add(new String[]{"float", "Scale Y"});
            arrayList.add(new String[]{"float", "Trans X"});
            arrayList.add(new String[]{"float", "Trans Y"});
            arrayList.add(new String[]{"float", "Rotation"});
            arrayList.add(new String[]{"float", "Rotation X"});
            arrayList.add(new String[]{"float", "Rotation Y"});
            return arrayList;
        }
        if (Intrinsics.areEqual(SEGMENTATION, fxName)) {
            arrayList.add(new String[]{"boolean", INVERSE_SEGMENT});
            arrayList.add(new String[]{"boolean", OUTPUT_MASK});
            return arrayList;
        }
        if (Intrinsics.areEqual("Crop", fxName)) {
            arrayList.add(new String[]{"float", "Bounding Top"});
            arrayList.add(new String[]{"float", "Bounding Left"});
            arrayList.add(new String[]{"float", "Bounding Right"});
            arrayList.add(new String[]{"float", "Bounding Bottom"});
        }
        return arrayList;
    }

    public final Map<String, String> getKeyToAdjustFxMap() {
        HashMap map = new HashMap();
        map.put(ADJUST_AMOUNT, FX_SHARPEN);
        map.put(ADJUST_DEGREE, FX_VIGNETTE);
        map.put(ADJUST_BLACKPOINT, ADJUST_TYPE_BASIC_IMAGE_ADJUST);
        map.put(ADJUST_TINT, ADJUST_TINT);
        map.put(ADJUST_TEMPERATURE, ADJUST_TINT);
        map.put(ADJUST_SHADOW, ADJUST_TYPE_BASIC_IMAGE_ADJUST);
        map.put(ADJUST_HIGHTLIGHT, ADJUST_TYPE_BASIC_IMAGE_ADJUST);
        map.put(ADJUST_SATURATION, ADJUST_TYPE_BASIC_IMAGE_ADJUST);
        map.put(ADJUST_CONTRAST, ADJUST_TYPE_BASIC_IMAGE_ADJUST);
        map.put(ADJUST_BRIGHTNESS, ADJUST_TYPE_BASIC_IMAGE_ADJUST);
        return map;
    }
}
