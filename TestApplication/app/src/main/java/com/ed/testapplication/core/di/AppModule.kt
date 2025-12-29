package com.ed.testapplication.core.di

import com.ed.testapplication.core.network.BASE_URL
import com.ed.testapplication.data.api.StackApi
import com.ed.testapplication.data.repository.UsersRepositoryImpl
import com.ed.testapplication.domain.repository.UsersRepository
import com.ed.testapplication.domain.usecase.GetUserUseCase
import com.ed.testapplication.domain.usecase.SearchUsersUseCase
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideMoshi(): Moshi =
        Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

    @Provides
    fun provideApi(moshi: Moshi): StackApi =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(StackApi::class.java)

    @Provides
    fun provideRepository(api: StackApi): UsersRepository =
        UsersRepositoryImpl(api)

    @Provides
    fun provideSearchUseCase(repo: UsersRepository): SearchUsersUseCase =
        SearchUsersUseCase(repo)

    @Provides
    fun provideGetUserUseCase(repo: UsersRepository): GetUserUseCase =
        GetUserUseCase(repo)
}
