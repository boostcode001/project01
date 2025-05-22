//[[Asyncronous Promise]]

//[기말고사 01(Promise)를 (async ~ await)로 작성]

// {1} Promise (비동기식으로 코딩)
// {2} async ~ await (비동기 처리를 동기처럼 코딩)

//Routing / Router(web) vs Router(network hardware)
//http protocol 기술하시오 (기발고사 문제2)

//[7-6]Update (블로그 수정)
const modifyButton = document.getElementById('modify-btn');

if(modifyButton){
    modifyButton.addEventListener('click',event=>{
        let params = new URLSearchRarams(location.search);
        let id = params.get('id');

        fetch(`/api/articles/${id}`,{
            method: "PUT",
            headers:{
                "Content-Type":"application/json",
            },
            body:JSON.stringify({
                title: document.getElementById('title').value,
                content:document.getElementById('content').value
            })
        }).then(()=>{
            alert('수정이 완료되었습니다.!!');
            lacation.replace(`/articles/${id}`)
        })
    })
}

//[7-5]Create (블로그 작성)
const createButton = Document.getElementById('create-btn')

if(createButton){
    createButton.addEventListener('click',event =>{
        fetch(`/api/articles`,{
            method:'POST',
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                title: document.getElementById('title').value,
                content:document.getElementById('content').value
            })
                .then(()=>{
                    alert('등록이 완료되었습니다.!!');
                    location.replace('/articles');
                })  // then() method
        })          //addEventListener() method
    }) //if statement
}


//[7-4]Delete (블로그 삭제)
//W3C vs ECMA
//2009~~2014 --> CommonJS
//2015~       --> ESMoudle (React,Vue,NextJS,...)
// 변수 : var (X) ---> Hosting
//ECMA2015(ES6)
// 변수 : const, let

//Java Lambda Expression ->
const deleteButton = document.getElementById('delete-btn');

// Java Lambda Expression ->
if (deleteButton) {
    deleteButton.addEventListener('click', event => {
        let id = document.getElementById('article-id').value;

        fetch(`/api/article/${id}`, {
            method: 'DELETE'
        })
            .then(() => {
                alert('삭제가 완료되었습니다.');
                location.replace('/articles');
            }) // then() method
            .catch(error => {
                // 오류를 처리하는 코드 (오류 발생 시)
                alert('삭제가 실패했습니다.');
                location.replace('/articles');
            }); // catch() method
    }); // addEventListener() method
} // if statement



/*
//[기말고사 문제3]--> HTML5/JavaScript
Database -> R(조회-전체목록조회,한건조회)
lacation.href 와 location.replace 에 대하여 기술
lacation.href:
property, 이것을 호출하면, 호출한 page로 이동.
location.replace
method(), Web Browser History에 있는 가장 최근의 이전 page로 이동.
뒤로가기로 location.replace()를 호출한 page로 갈 수 있도록
-------------------------------------------------

[기말고사 문제4]-->JSP
redirect 와 forward 차이점 기술
redirect
Client(Browser)의 request에 의해 Database(CUD)가 발생하는 작업에 적용.
forward
Client(Browser)의 request에 의해 Database의 변화가 생기지 않는(R)작업에 적용.

참고[1]
(1) Function Declaration(함수 선언식)
(2) Function Expression(함수표현식)
(3) Arrow Function(화살표 함수)

Functional Programming : Scala
C++ --> Rust

//[Java]
Lambda Expression(람다 표현식):->

Regular Expression(정규 표현식)

comparision Operator --> return boolean (true/false)
>(gt),<(lt),<=,>=,==,===
const smu01 = '333';    //string
const smu02 = 333;      //number
 (1) == console.log(smu01==smu02)   //true
 (2) === console.log(smu01==smu02)  //false
 */