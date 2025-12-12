package com.example.a10homyakov23102;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

public class Draw2D extends View {

    private Paint mPaint = new Paint();
    private Rect mRect = new Rect();
    private Bitmap mBitmapAppleMan;
    private Bitmap mBitmapAndroidMan;

    public Draw2D(Context context) {
        super(context);

        Resources res = getResources();
        mBitmapAppleMan = BitmapFactory.decodeResource(res, R.drawable.appleman);
        mBitmapAndroidMan = BitmapFactory.decodeResource(res, R.drawable.android_man);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int colorBrown = Color.parseColor("#964B00");
        int colorBrownBlack = Color.parseColor("#693400");
        int pathColor = Color.parseColor("#505050");
        int skyColor = Color.parseColor("#87CEEB");

        int width = canvas.getWidth();
        int height = canvas.getHeight();

        float pedestalWidth = width * 0.4f;
        float pedestalHeight = height * 0.25f;
        float pedestalLeft = width * 0.05f;
        float pedestalTop = height - pedestalHeight - (height * 0.35f);

        mPaint.setColor(skyColor);
        canvas.drawRect(width,height,0,0,mPaint);

        canvas.save();
        canvas.rotate(-5, pedestalLeft + pedestalWidth / 2, pedestalTop + pedestalHeight / 2);

        mPaint.setColor(colorBrown);
        canvas.drawRect(pedestalLeft, pedestalTop, pedestalLeft + pedestalWidth, pedestalTop + pedestalHeight, mPaint);

        mPaint.setColor(colorBrownBlack);
        canvas.drawRect(pedestalLeft, pedestalTop + pedestalHeight * 0.2f,
                pedestalLeft + pedestalWidth, pedestalTop + pedestalHeight * 0.25f, mPaint);
        canvas.drawRect(pedestalLeft + pedestalWidth * 0.2f, pedestalTop + pedestalHeight * 0.2f,
                pedestalLeft + pedestalWidth * 0.8f, pedestalTop + pedestalHeight * 0.4f, mPaint);

        canvas.restore();

        mPaint.setColor(pathColor);
        float roadHeight = height * 0.15f;
        canvas.drawRect(0, height - roadHeight, width, height, mPaint);

        if (mBitmapAndroidMan != null) {
            float androidX = pedestalLeft + pedestalWidth * 0.2f;
            float androidY = pedestalTop - pedestalHeight * 1.55f;

            canvas.save();
            canvas.rotate(-5, androidX + (float) mBitmapAndroidMan.getWidth() / 2, androidY + mBitmapAndroidMan.getHeight() / 2);
            canvas.drawBitmap(mBitmapAndroidMan, androidX, androidY, mPaint);
            canvas.restore();
        }

        if (mBitmapAppleMan != null) {
            float appleX = pedestalLeft + pedestalWidth * 0.8f;
            float appleY = pedestalTop + pedestalHeight * 0.7f;

            canvas.save();
            canvas.rotate(10, appleX + mBitmapAppleMan.getWidth() / 2, appleY + mBitmapAppleMan.getHeight() / 2);
            canvas.drawBitmap(mBitmapAppleMan, appleX, appleY, mPaint);
            canvas.restore();
        }

        String title = "Царь всех OS";
        mPaint.setColor(Color.WHITE);
        mPaint.setTextSize(height * 0.045f);
        mPaint.setAntiAlias(true);

        mPaint.getTextBounds(title, 0, title.length(), mRect);
        float textX = pedestalLeft + pedestalWidth * 0.3f;
        float textY = pedestalTop + pedestalHeight * 0.35f;

        canvas.save();
        canvas.rotate(-5, textX + mRect.exactCenterX(), textY + mRect.exactCenterY());
        canvas.drawText(title, textX, textY, mPaint);
        canvas.restore();

        mPaint.setColor(Color.YELLOW);
        mPaint.setAntiAlias(true);
        float sunRadius = height * 0.08f;
        canvas.drawCircle(0 + sunRadius + 50, sunRadius + 50, sunRadius, mPaint);

    }
}