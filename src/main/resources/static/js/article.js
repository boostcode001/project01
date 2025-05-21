//[[Asyncronous Promise]]

//[기말고사 01(Promise)를 (async ~ await)로 작성]

// {1} Promise (비동기식으로 코딩)
// {2} async ~ await (비동기 처리를 동기처럼 코딩)

//Routing / Router(web) vs Router(network hardware)
//http protocol 공부하기 (기발고사 문제2)

//[7-6]Update (블로그 수정)
const modifyButton = document.getElementById('modify-btn');

if(modifyButton){
    modifyButton.addEventListener('click',event=>{
        let params = new URL URLSearchRarams(location.search);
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
            }); // then() method
    }); // addEventListener() method
} // if statement



//[기말고사 문제3]--> HTML5/JavaScript
//lacation.href
//location.replace 에 대하여 기술

//[기말고사 문제4]-->JSP
//redirect 와 forward 차이점 기술

/*
comparision Operator --> return boolean (true/false)
>(gt),<(lt),<=,>=,==,===
const smu01 = '333';    //string
const smu02 = 333;      //number
 (1) == console.log(smu01==smu02)   //true
 (2) === console.log(smu01==smu02)  //false
 */