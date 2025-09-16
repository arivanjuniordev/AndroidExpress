# Projeto Ganhei na Mega

Este é um projeto Android simples desenvolvido como parte do curso **Android Express** ministrado por [Tiago Aguiar](https://tiagoaguiar.dev/android-express). O objetivo do aplicativo é gerar números aleatórios para jogos da Mega-Sena.

## 📱 Funcionalidades

O aplicativo possui uma interface simples e direta com as seguintes funcionalidades:

*   **Gerar Números:** O usuário pode inserir um número entre 6 e 15 para definir a quantidade de dezenas que deseja gerar.
*   **Exibir Resultado:** Ao clicar no botão "Gerar", o aplicativo sorteia os números aleatoriamente (sem repetição) e os exibe na tela.
*   **Validação de Entrada:** O sistema valida se o número inserido está dentro do intervalo permitido (6 a 15), exibindo uma mensagem de erro caso contrário.
*   **Salvar Última Aposta:** Utilizando `SharedPreferences`, o aplicativo salva a última aposta gerada. Ao abrir o app novamente, essa aposta é exibida na tela, permitindo que o usuário veja seu último jogo.

## 🛠️ Tecnologias e Conceitos Aplicados

Este projeto foi desenvolvido em **Kotlin** e aborda vários conceitos fundamentais do desenvolvimento Android, incluindo:

*   **Componentes de UI:** Uso de `EditText` para entrada de dados, `TextView` para exibição de resultados e `Button` para interação do usuário.
*   **Layouts:** Construção da interface com `ConstraintLayout`.
*   **Event Handling:** Captura de eventos de clique com `setOnClickListener`.
*   **Lógica em Kotlin:** Manipulação de strings, conversão de tipos (`toInt`), uso de condicionais (`if/else`) e laços de repetição (`while`).
*   **Coleções:** Utilização de `mutableSetOf<Int>` para garantir que os números gerados não se repitam.
*   **Geração de Números Aleatórios:** Uso da classe `kotlin.random.Random` para sortear as dezenas.
*   **Persistência de Dados Simples:** Armazenamento local de dados (a última aposta) usando `SharedPreferences`.
*   **Feedback ao Usuário:** Exibição de mensagens temporárias com `Toast`.

## 🎓 Sobre o Curso Android Express

Este projeto é um excelente exemplo prático do que é ensinado no curso **Android Express**. O curso foca em levar o aluno do zero aos conceitos essenciais do desenvolvimento Android de forma rápida e objetiva, construindo aplicações reais e consolidando o conhecimento fundamental para se tornar um desenvolvedor Android.

Para mais informações sobre o curso, acesse: [https://tiagoaguiar.dev/android-express](https://tiagoaguiar.dev/android-express)

## Como Executar o Projeto

1.  Clone este repositório.
2.  Abra o projeto no Android Studio.
3.  Execute o aplicativo em um emulador ou em um dispositivo Android físico.

